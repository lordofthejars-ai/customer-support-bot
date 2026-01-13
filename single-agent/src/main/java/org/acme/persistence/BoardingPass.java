package org.acme.persistence;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;

@Entity
public class BoardingPass extends PanacheEntityBase {

    public BoardingPass() {
    }

    public BoardingPass(BoardingPassId id, Integer boardingNo, String seatNo) {
        this.id = id;
        this.boardingNo = boardingNo;
        this.seatNo = seatNo;
    }

    @EmbeddedId
    public BoardingPassId id;

    public Integer boardingNo;
    public String seatNo;
}
