package es.etg.dam.pmdm.basededatosarg

import androidx.room.*

@Dao
interface ClienteDao {

    @Query("SELECT * FROM cliente")
    suspend fun getAll(): List<ClienteEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(cliente: ClienteEntity)

    @Delete
    suspend fun delete(cliente: ClienteEntity)
}