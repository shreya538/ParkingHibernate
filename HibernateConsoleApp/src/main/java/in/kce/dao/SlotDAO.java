package in.kce.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

import in.kce.entity.Slot;
import in.kce.util.HibernateUtil;

public class SlotDAO {

    public Slot findSlot(String slotID) throws Exception {

        Session con = HibernateUtil.getSessionFactory().openSession();

        Slot s = con.get(Slot.class, slotID);

        con.close();

        return s;
    }

    public List<Slot> viewAllSlots() throws Exception {

        Session con = HibernateUtil.getSessionFactory().openSession();

        List<Slot> list = con
                .createQuery("FROM Slot", Slot.class)
                .list();

        con.close();

        return list;
    }

    public boolean insertSlot(Slot slot) throws Exception {

        Session con = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = con.beginTransaction();

        con.save(slot);//merge

        tx.commit();
        con.close();

        return true;
    }

    public boolean updateOccupiedCount(String slotID, int newCount) throws Exception {

        Session con = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = con.beginTransaction();

        Slot s = con.get(Slot.class, slotID);

        if (s != null) {
            s.setOccupiedCount(newCount);
            con.update(s);//persist
            tx.commit();
            con.close();
            return true;
        }

        con.close();
        return false;
    }

    public boolean deleteSlot(String slotID) throws Exception {

        Session con = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = con.beginTransaction();

        Slot s = con.get(Slot.class, slotID);

        if (s != null) {
            con.delete(s);//remove
            tx.commit();
            con.close();
            return true;
        }

        con.close();
        return false;
    }
}
