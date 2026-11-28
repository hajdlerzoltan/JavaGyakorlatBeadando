
package org.example.demo.repository;

import org.example.demo.entity.Torony;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ToronyRepository extends JpaRepository<Torony, Integer> {

    // Szélerőművek száma megyénként
    @Query("""
            SELECT t.helyszin.megye.nev, SUM(t.darab)
            FROM Torony t
            GROUP BY t.helyszin.megye.nev
            ORDER BY SUM(t.darab) DESC
            """)
    List<Object[]> findDarabByMegye();

    // Szélerőművek száma régiónként
    @Query("""
            SELECT t.helyszin.megye.regio, SUM(t.darab)
            FROM Torony t
            GROUP BY t.helyszin.megye.regio
            ORDER BY SUM(t.darab) DESC
            """)
    List<Object[]> findDarabByRegio();

    // Telepített szélerőművek száma évenként
    @Query("""
            SELECT t.kezdev, SUM(t.darab)
            FROM Torony t
            GROUP BY t.kezdev
            ORDER BY t.kezdev ASC
            """)
    List<Object[]> findDarabByEv();

}
