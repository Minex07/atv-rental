DELIMITER //
CREATE FUNCTION calculeaza_total(
    data_start DATE,
    data_end DATE,
    pret_pe_zi DECIMAL(10,2)
)
RETURNS DECIMAL(10,2)
DETERMINISTIC
BEGIN
    RETURN (DATEDIFF(data_end, data_start) + 1) * pret_pe_zi;
END;
//

CREATE FUNCTION pret_atv_pe_zi(atv_id INT)
RETURNS DECIMAL(10,2)
DETERMINISTIC
BEGIN
    DECLARE pret DECIMAL(10,2);
    SELECT pret_pe_zi INTO pret FROM atvuri WHERE id_atv = atv_id;
    RETURN pret;
END;
//

CREATE FUNCTION stoc_atv(atv_id INT)
RETURNS INT
DETERMINISTIC
BEGIN
    DECLARE stoc_curent INT;
    SELECT stoc INTO stoc_curent FROM atvuri WHERE id_atv = atv_id;
    RETURN stoc_curent;
END;
//

CREATE PROCEDURE rezervari_client(IN client_id INT)
BEGIN
    DECLARE rez_id, atv_id INT;
    DECLARE data_start, data_end DATE;
    DECLARE done INT DEFAULT 0;

    DECLARE cur CURSOR FOR 
        SELECT id_rezervare, id_atv, data_inceput, data_sfarsit
        FROM rezervari
        WHERE id_client = client_id;

    DECLARE CONTINUE HANDLER FOR NOT FOUND SET done = 1;

    OPEN cur;
    read_loop: LOOP
        FETCH cur INTO rez_id, atv_id, data_start, data_end;
        IF done THEN
            LEAVE read_loop;
        END IF;
        SELECT CONCAT('Rezervare ID: ', rez_id, ', ATV ID: ', atv_id, ', De la: ', data_start, ' pana la: ', data_end) AS Info;
    END LOOP;
    CLOSE cur;
END;
//

CREATE PROCEDURE actualizeaza_pret_atv(IN atv_id INT, IN nou_pret DECIMAL(10,2))
BEGIN
    UPDATE atvuri
    SET pret_pe_zi = nou_pret
    WHERE id_atv = atv_id;
END;
//

CREATE PROCEDURE resetare_stoc_atvuri(
    IN valoare_stoc INT
)
BEGIN
    UPDATE atvuri
    SET stoc = valoare_stoc;
END;
//


CREATE TRIGGER trg_calcul_pret_total
BEFORE INSERT ON rezervari
FOR EACH ROW
BEGIN
    DECLARE pret_zi DECIMAL(10,2);

    SELECT pret_pe_zi INTO pret_zi
    FROM atvuri
    WHERE id_atv = NEW.id_atv;

    SET NEW.pret_total = calculeaza_total(NEW.data_inceput, NEW.data_sfarsit, pret_zi);
END;
//

CREATE TRIGGER trg_scade_stoc
AFTER INSERT ON rezervari
FOR EACH ROW
BEGIN
    UPDATE atvuri
    SET stoc = stoc - 1
    WHERE id_atv = NEW.id_atv AND stoc > 0;
END;
//

CREATE TRIGGER trg_restaurare_stoc
AFTER DELETE ON rezervari
FOR EACH ROW
BEGIN
    UPDATE atvuri
    SET stoc = stoc + 1
    WHERE id_atv = OLD.id_atv;
END;
//

DELIMITER ;
