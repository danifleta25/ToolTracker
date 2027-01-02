package com.example.tooltracker.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.tooltracker.model.DetalleParte;
import com.example.tooltracker.model.Empleado;
import com.example.tooltracker.model.Herramienta;
import com.example.tooltracker.model.ParteDiario;

import java.util.ArrayList;
import java.util.List;

public class GestionDB extends SQLiteOpenHelper {

    private static final String NOMBRE_DB = "tooltracker.db";
    private static final int VERSION_DB = 1;


    public GestionDB(Context context) {
        super(context, NOMBRE_DB, null, VERSION_DB);
    }


    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE EMPLEADO (" +
                "id_empleado INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "dni VARCHAR(15) NOT NULL UNIQUE, " +
                "nombre VARCHAR(50) NOT NULL, " +
                "apellidos VARCHAR(100) NOT NULL, " +
                "rol VARCHAR(20) NOT NULL, " +
                "usuario VARCHAR(50) UNIQUE, " +
                "contraseña VARCHAR(50)" +
                ");");

        db.execSQL("CREATE TABLE HERRAMIENTA (" +
                "id_herramienta INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre VARCHAR(50) NOT NULL, " +
                "categoria VARCHAR(50) NOT NULL, " +
                "stock_total INT NOT NULL, " +
                "stock_disponible INT NOT NULL, " +
                "estado VARCHAR(20) NOT NULL" +
                ");");

        db.execSQL("CREATE TABLE PARTE_DIARIO (" +
                "id_parte INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_jefe_equipo INT NOT NULL, " +
                "fecha VARCHAR(10) NOT NULL, " +
                "estado VARCHAR(10) NOT NULL, " +
                "observaciones VARCHAR(255), " +
                "FOREIGN KEY (id_jefe_equipo) REFERENCES EMPLEADO(id_empleado)" +
                ");");

        db.execSQL("CREATE TABLE PARTE_OPERARIO (" +
                "id_parte INT NOT NULL, " +
                "id_empleado INT NOT NULL, " +
                "PRIMARY KEY (id_parte, id_empleado), " +
                "FOREIGN KEY (id_parte) REFERENCES PARTE_DIARIO(id_parte), " +
                "FOREIGN KEY (id_empleado) REFERENCES EMPLEADO(id_empleado)" +
                ");");

        db.execSQL("CREATE TABLE DETALLE_PARTE (" +
                "id_detalle INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_parte INT NOT NULL, " +
                "id_herramienta INT NOT NULL, " +
                "cantidad_retirada INT NOT NULL, " +
                "estado_retorno VARCHAR(20) NOT NULL, " +
                "incidencia VARCHAR(255), " +
                "FOREIGN KEY (id_parte) REFERENCES PARTE_DIARIO(id_parte), " +
                "FOREIGN KEY (id_herramienta) REFERENCES HERRAMIENTA(id_herramienta)" +
                ");");

        // Usuario administrador inicial para poder probar el login
        ContentValues admin = new ContentValues();
        admin.put("dni", "00000000A");
        admin.put("nombre", "Admin");
        admin.put("apellidos", "Centre Verd");
        admin.put("rol", "Encargado");
        admin.put("usuario", "admin");
        admin.put("contraseña", "admin123");
        db.insert("EMPLEADO", null, admin);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS DETALLE_PARTE");
        db.execSQL("DROP TABLE IF EXISTS PARTE_OPERARIO");
        db.execSQL("DROP TABLE IF EXISTS PARTE_DIARIO");
        db.execSQL("DROP TABLE IF EXISTS HERRAMIENTA");
        db.execSQL("DROP TABLE IF EXISTS EMPLEADO");
        onCreate(db);
    }


    public Empleado comprobarLogin(String user, String pass) {
        SQLiteDatabase db = this.getReadableDatabase();
        Empleado emp = null;
        Cursor cursor = db.rawQuery(
                "SELECT id_empleado, dni, nombre, apellidos, rol, " +
                        "usuario, contraseña FROM EMPLEADO WHERE usuario = ? AND contraseña = ?",
                new String[]{user, pass}
        );
        if (cursor.moveToFirst()) {
            emp = new Empleado(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5),
                    cursor.getString(6)
            );
        }
        cursor.close();
        return emp;
    }


    public boolean guardarHerramienta(Herramienta h) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nombre", h.getNombre());
        cv.put("categoria", h.getCategoria());
        cv.put("stock_total", h.getStockTotal());
        cv.put("stock_disponible", h.getStockDisponible());
        cv.put("estado", h.getEstado());
        return db.insert("HERRAMIENTA", null, cv) != -1;
    }

    public boolean guardarEmpleado(Empleado e) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("dni", e.getDni());
        cv.put("nombre", e.getNombre());
        cv.put("apellidos", e.getApellidos());
        cv.put("rol", e.getRol());
        cv.put("usuario", e.getUsuario());
        cv.put("contraseña", e.getPassword());
        return db.insert("EMPLEADO", null, cv) != -1;
    }

    public List<Herramienta> obtenerHerramientas() {
        List<Herramienta> lista = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT id_herramienta, nombre, categoria, stock_total, stock_disponible, estado " +
                        "FROM HERRAMIENTA ORDER BY nombre ASC",
                null
        );

        if (cursor.moveToFirst()) {
            do {
                lista.add(new Herramienta(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getInt(3),
                        cursor.getInt(4),
                        cursor.getString(5)
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    public List<Empleado> obtenerEmpleados() {
        List<Empleado> lista = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT id_empleado, dni, nombre, apellidos, rol, usuario, contraseña " +
                        "FROM EMPLEADO ORDER BY rol ASC, nombre ASC",
                null
        );

        if (cursor.moveToFirst()) {
            do {
                lista.add(new Empleado(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getString(6)
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    public boolean crearParteSalida(ParteDiario p, List<Empleado> operarios, List<DetalleParte> detalles) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.beginTransaction();
        try {
            ContentValues cvParte = new ContentValues();
            cvParte.put("id_jefe_equipo", p.getIdJefeEquipo());
            cvParte.put("fecha", p.getFecha());
            cvParte.put("estado", "Abierto");
            cvParte.put("observaciones", p.getObservaciones());

            long idParte = db.insert("PARTE_DIARIO", null, cvParte);
            if (idParte == -1) return false;

            for (Empleado op : operarios) {
                ContentValues cvOp = new ContentValues();
                cvOp.put("id_parte", idParte);
                cvOp.put("id_empleado", op.getIdEmpleado());
                if (db.insert("PARTE_OPERARIO", null, cvOp) == -1) return false;
            }

            for (DetalleParte d : detalles) {
                ContentValues cvDet = new ContentValues();
                cvDet.put("id_parte", idParte);
                cvDet.put("id_herramienta", d.getIdHerramienta());
                cvDet.put("cantidad_retirada", d.getCantidadRetirada());
                cvDet.put("estado_retorno", "Pendiente");
                cvDet.put("incidencia", d.getIncidencia());
                if (db.insert("DETALLE_PARTE", null, cvDet) == -1) return false;

                // Descontar del stock del almacén
                //Primero comprobamos que haya suficiente stock
                Cursor c = db.rawQuery(
                        "SELECT stock_disponible FROM HERRAMIENTA WHERE id_herramienta = ?",
                        new String[]{String.valueOf(d.getIdHerramienta())}
                );
                if (!c.moveToFirst() || c.getInt(0) < d.getCantidadRetirada()) {
                    c.close();
                    return false; // Hace rollback automático al salir del try sin setTransactionSuccessful()
                }
                c.close();

                db.execSQL(
                        "UPDATE HERRAMIENTA SET stock_disponible = stock_disponible - ? " +
                                "WHERE id_herramienta = ? AND stock_disponible >= ?",
                        new Object[]{d.getCantidadRetirada(), d.getIdHerramienta(), d.getCantidadRetirada()}
                );
            }

            db.setTransactionSuccessful();
            return true;
        } finally {
            db.endTransaction();
        }
    }

    public boolean cerrarParteChecklist(int idParte, List<DetalleParte> detalles) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.beginTransaction();
        try {
            for (DetalleParte d : detalles) {
                ContentValues cvDet = new ContentValues();
                cvDet.put("estado_retorno", d.getEstadoRetorno());
                cvDet.put("incidencia", d.getIncidencia());
                db.update("DETALLE_PARTE", cvDet, "id_detalle = ?",
                        new String[]{String.valueOf(d.getIdDetalle())});

                // Reponer stock si se devuelve la herramienta correctamente
                if ("Devuelta".equalsIgnoreCase(d.getEstadoRetorno())) {
                    db.execSQL(
                            "UPDATE HERRAMIENTA SET stock_disponible = stock_disponible + ? " +
                                    "WHERE id_herramienta = ?",
                            new Object[]{d.getCantidadRetirada(), d.getIdHerramienta()}
                    );
                }
            }

            ContentValues cvParte = new ContentValues();
            cvParte.put("estado", "Cerrado");
            db.update("PARTE_DIARIO", cvParte, "id_parte = ?",
                    new String[]{String.valueOf(idParte)});

            db.setTransactionSuccessful();
            return true;
        } finally {
            db.endTransaction();
        }
    }

}
