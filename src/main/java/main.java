import clases.Llibre;
import validadors.validadors;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class main {

    static Scanner sc = new Scanner(System.in);

    static final String URL = "jdbc:mysql://localhost:3306/bibliotech";
    static final String USER = "root";
    static final String PASSWORD = "KeepCalm21.";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // OPCIO 1 - SELECT Mostrar llibres publicats despres d'un any
    public static void mostrarLlibres() {
        String sql = "SELECT l.id_llibre, l.titol, l.isbn, " +
                "l.any_publicacio, a.nom " +
                "FROM llibres l " +
                "INNER JOIN autors a ON l.id_autor = a.id_autor " +
                "WHERE l.any_publicacio > ?";
        try (Connection con = conectar()) {
            System.out.print("Introdueix l'any de publicacio: ");
            int any = validadors.validarAny(sc);
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, any);
                try (ResultSet rs = ps.executeQuery()) {
                    boolean trobat = false;
                    while (rs.next()) {
                        System.out.println(
                                "ID: " + rs.getInt("id_llibre") +
                                        " | Titol: " + rs.getString("titol") +
                                        " | ISBN: " + rs.getString("isbn") +
                                        " | Any: " + rs.getInt("any_publicacio") +
                                        " | Autor: " + rs.getString("nom")
                        );
                        trobat = true;
                    }
                    if (!trobat) {
                        System.out.println("No s'han trobat llibres.");
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar els llibres: " + e.getMessage());
        }
    }


    // OPCIO 2 - INSERT Inserir llibres nous
    public static void afegirLlibre() {
        String sql = "INSERT INTO llibres " +
                "(titol, isbn, any_publicacio, id_autor) " +
                "VALUES (?, ?, ?, ?)";
        try (Connection con = conectar()) {
            System.out.print("Titol del llibre: ");
            String titol = validadors.validarText(sc);
            System.out.print("ISBN: ");
            String isbn = validadors.validarText(sc);
            while (!validadors.comprovaISBN(isbn)) {
                System.out.print("ISBN no valid. Torna-ho a introduir: ");
                isbn = validadors.validarText(sc);
            }
            System.out.print("Any de publicacio: ");
            int any = validadors.validarAny(sc);
            System.out.print("ID de l'autor: ");
            int idAutor = validadors.validarInteger(sc);
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, titol);
                ps.setString(2, isbn);
                ps.setInt(3, any);
                ps.setInt(4, idAutor);
                int files = ps.executeUpdate();
                if (files > 0) {
                    System.out.println("Llibre afegit correctament.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al inserir el llibre: " + e.getMessage());
        }
    }

    // OPCIO 3 - UPDATE Modificar l'autor d'un llibre mitjancant el seu ID
    public static void modificaAutorLlibre() {
        String sql = "UPDATE llibres SET id_autor = ? WHERE id_llibre = ?";
        try (Connection con = conectar()) {
            System.out.print("Introdueix l'ID del llibre: ");
            int idLlibre = validadors.validarInteger(sc);
            System.out.print("Introdueix el nou ID de l'autor: ");
            int idAutor = validadors.validarInteger(sc);
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, idAutor);
                ps.setInt(2, idLlibre);
                int files = ps.executeUpdate();
                if (files > 0) {
                    System.out.println("Autor modificat correctament.");
                } else {
                    System.out.println("No existeix cap llibre amb aquest ID.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al modificar l'autor: " + e.getMessage());
        }
    }


    // OPCIO 4 - DELETE Eliminar un llibre mitjancant el seu ID
    public static void eliminaLlibre() {
        String sql = "DELETE FROM llibres WHERE id_llibre = ?";
        try (Connection con = conectar()) {
            System.out.print("Introdueix l'ID del llibre que vols eliminar: ");
            int id = validadors.validarInteger(sc);
            System.out.print("Estas segur que vols eliminar aquest llibre? (S/N): ");
            String resposta = sc.nextLine().trim();
            if (resposta.equalsIgnoreCase("S")) {
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, id);
                    int files = ps.executeUpdate();
                    if (files > 0) {
                        System.out.println("Llibre eliminat correctament.");
                    } else {
                        System.out.println("No existeix cap llibre amb aquest ID.");
                    }
                }

            } else {
                System.out.println("Operacio cancel·lada.");
            }
        } catch (SQLException e) {
            System.out.println("No s'ha pogut eliminar el llibre: " + e.getMessage());
            System.out.println("Pot ser que estigui relacionat amb un prestec o amb l'historic.");
        }
    }


    // OPCIO 5 - LLISTAT DE PRESTECS Mostrar titol, autor i usuari
    public static void llistatPrestecs() {
        String sql = "SELECT p.id_prestec, p.data_prestec, p.estat, " +
                "l.titol, a.nom AS autor, u.nom AS usuari " +
                "FROM prestecs p " +
                "INNER JOIN usuaris u ON p.id_usuari = u.id_usuari " +
                "INNER JOIN detalls_prestec d ON p.id_prestec = d.id_prestec " +
                "INNER JOIN llibres l ON d.id_llibre = l.id_llibre " +
                "INNER JOIN autors a ON l.id_autor = a.id_autor " +
                "ORDER BY p.data_prestec DESC";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            boolean trobat = false;
            while (rs.next()) {
                System.out.println(
                        "Prestec: " + rs.getInt("id_prestec") +
                                " | Data: " + rs.getDate("data_prestec") +
                                " | Estat: " + rs.getString("estat") +
                                " | Llibre: " + rs.getString("titol") +
                                " | Autor: " + rs.getString("autor") +
                                " | Usuari: " + rs.getString("usuari")
                );
                trobat = true;
            }
            if (!trobat) {
                System.out.println("No hi ha prestecs registrats.");
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar els prestecs: " + e.getMessage());
        }
    }

    // OPCIO 6 - LLISTAT PER AUTOR Mostrar el nombre de llibres de cada autor
    public static void llistatPerAutor() {
        String sql = "SELECT a.id_autor, a.nom, COUNT(l.id_llibre) AS total " +
                "FROM autors a " +
                "LEFT JOIN llibres l ON a.id_autor = l.id_autor " +
                "GROUP BY a.id_autor, a.nom " +
                "ORDER BY total DESC";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id_autor") +
                                " | Autor: " + rs.getString("nom") +
                                " | Total llibres: " + rs.getInt("total")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar els autors: " + e.getMessage());
        }
    }

    // OPCIO 7 - BUSCAR PER AUTOR Retorna una llista de llibres d'un autor
    public static List<Llibre> buscarPerAutor(String autor) {
        List<Llibre> llibres = new ArrayList<>();
        String sql = "SELECT l.id_llibre, l.titol, l.isbn, " +
                "l.any_publicacio, l.disponible, a.nom " +
                "FROM llibres l " +
                "INNER JOIN autors a ON l.id_autor = a.id_autor " +
                "WHERE a.nom LIKE ?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + autor + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Llibre llibre = new Llibre(
                            rs.getInt("id_llibre"),
                            rs.getString("titol"),
                            rs.getString("isbn"),
                            rs.getInt("any_publicacio"),
                            rs.getBoolean("disponible"),
                            rs.getString("nom")
                    );
                    llibres.add(llibre);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar llibres per autor: " + e.getMessage());
        }
        return llibres;
    }


    public static void mostrarLlibresPerAutor() {
        System.out.print("Introdueix el nom de l'autor: ");
        String autor = validadors.validarText(sc);
        List<Llibre> llibres = buscarPerAutor(autor);
        if (llibres.isEmpty()) {
            System.out.println("No s'han trobat llibres d'aquest autor.");
            return;
        }
        for (Llibre llibre : llibres) {
            System.out.println(llibre);
        }
    }


    // OPCIO 8 - EXECUTAR PROCEDIMENT Utilitzar CallableStatement
    public static void executaProcediment() {
        String sql = "{CALL llibres_per_autor(?)}";
        try (Connection con = conectar();
             CallableStatement cs = con.prepareCall(sql)) {
            System.out.print("Introdueix el nom de l'autor: ");
            String autor = validadors.validarText(sc);
            cs.setString(1, autor);
            try (ResultSet rs = cs.executeQuery()) {
                boolean trobat = false;
                while (rs.next()) {
                    System.out.println(
                            "ID: " + rs.getInt("id_llibre") +
                                    " | Titol: " + rs.getString("titol") +
                                    " | ISBN: " + rs.getString("isbn") +
                                    " | Any: " + rs.getInt("any_publicacio")
                    );
                    trobat = true;
                }
                if (!trobat) {
                    System.out.println("Aquest autor no te llibres registrats.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al executar el procediment: " + e.getMessage());
        }
    }


    // OPCIO 9 - CREAR UN PRESTEC TRANSACCIO ACID
    public static void crearPrestec() {
        String sqlPrestec = "INSERT INTO prestecs (id_usuari) VALUES (?)";
        String sqlDetall = "INSERT INTO detalls_prestec " +
                "(id_prestec, id_llibre, data_devolucio_prevista) " +
                "VALUES (?, ?, ?)";
        String sqlDisponibilitat = "UPDATE llibres " +
                "SET disponible = FALSE " +
                "WHERE id_llibre = ? AND disponible = TRUE";
        String sqlHistoric = "INSERT INTO historic_moviments " +
                "(id_llibre, tipus_moviment) VALUES (?, 'PRESTEC')";
        Connection con = null;
        try {
            con = conectar();
            con.setAutoCommit(false);
            System.out.print("Introdueix l'ID de l'usuari: ");
            int idUsuari = validadors.validarInteger(sc);
            System.out.print("Quants llibres vols prestar?: ");
            int quantitat = validadors.validarInteger(sc);
            System.out.print("Data prevista de devolucio (AAAA-MM-DD): ");
            LocalDate dataDevolucio = validadors.validarData(sc);
            if (dataDevolucio.isBefore(LocalDate.now())) {
                throw new SQLException("La data de devolucio no pot ser anterior a avui.");
            }
            // PAS A - CREAR EL PRESTEC
            int idPrestec;
            try (PreparedStatement ps = con.prepareStatement(
                    sqlPrestec, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, idUsuari);
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (!rs.next()) {
                        throw new SQLException("No s'ha pogut crear el prestec.");
                    }
                    idPrestec = rs.getInt(1);
                }
            }
            // PAS B - AFEGIR ELS LLIBRES
            // PAS C - ACTUALITZAR DISPONIBILITAT
            // PAS D - ACTUALITZAR HISTORIC
            Set<Integer> idsIntroduits = new HashSet<>();
            for (int i = 0; i < quantitat; i++) {
                System.out.println("Llibre " + (i + 1));
                System.out.print("Introdueix l'ID del llibre: ");
                int idLlibre = validadors.validarInteger(sc);
                if (!idsIntroduits.add(idLlibre)) {
                    throw new SQLException("No pots introduir el mateix llibre dues vegades.");
                }
                // COMPROVAR I BLOQUEJAR LA DISPONIBILITAT
                try (PreparedStatement ps = con.prepareStatement(
                        "SELECT disponible FROM llibres WHERE id_llibre = ? FOR UPDATE")) {
                    ps.setInt(1, idLlibre);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException("El llibre no existeix.");
                        }
                        if (!rs.getBoolean("disponible")) {
                            throw new SQLException("El llibre no esta disponible.");
                        }
                    }
                }

                // INSERTAR DETALL DEL PRESTEC
                try (PreparedStatement ps = con.prepareStatement(sqlDetall)) {
                    ps.setInt(1, idPrestec);
                    ps.setInt(2, idLlibre);
                    ps.setDate(3, Date.valueOf(dataDevolucio));
                    ps.executeUpdate();
                }
                // ACTUALITZAR DISPONIBILITAT
                try (PreparedStatement ps = con.prepareStatement(sqlDisponibilitat)) {
                    ps.setInt(1, idLlibre);
                    int files = ps.executeUpdate();
                    if (files != 1) {
                        throw new SQLException("No s'ha pogut actualitzar la disponibilitat.");
                    }
                }
                // REGISTRAR EL MOVIMENT HISTORIC
                try (PreparedStatement ps = con.prepareStatement(sqlHistoric)) {
                    ps.setInt(1, idLlibre);
                    ps.executeUpdate();
                }
            }

            // CONFIRMAR TRANSACCIO
            con.commit();
            System.out.println("Prestec creat correctament.");
            System.out.println("ID del prestec: " + idPrestec);
        } catch (Exception e) {
            if (con != null) {
                try {
                    con.rollback();
                    System.out.println("Error. S'ha executat ROLLBACK.");
                } catch (SQLException ex) {
                    System.out.println("Error en executar ROLLBACK: " + ex.getMessage());
                }
            }

            System.out.println("No s'ha pogut crear el prestec: " + e.getMessage());
        } finally {
            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException e) {
                    System.out.println("Error al tancar la connexio: " + e.getMessage());
                }
            }
        }
    }

    public static void llegeixMenu() {
        int op;
        do {
            System.out.println("\n======================================");
            System.out.println("     SISTEMA GESTOR DE BIBLIOTECA");
            System.out.println("======================================");
            System.out.println("1. Mostrar llibres despres d'un any");
            System.out.println("2. Inserir un llibre nou");
            System.out.println("3. Modificar autor d'un llibre");
            System.out.println("4. Eliminar un llibre");
            System.out.println("5. Llistat de prestecs");
            System.out.println("6. Llistat de llibres per autor");
            System.out.println("7. Buscar llibres per autor");
            System.out.println("8. Executar procediment emmagatzemat");
            System.out.println("9. Crear un prestec");
            System.out.println("0. Sortir");
            System.out.print("\nSelecciona una opcio: ");
            op = validadors.validarIntegerMenu(sc);
            switch (op) {
                case 1:
                    mostrarLlibres();
                    break;
                case 2:
                    afegirLlibre();
                    break;
                case 3:
                    modificaAutorLlibre();
                    break;
                case 4:
                    eliminaLlibre();
                    break;
                case 5:
                    llistatPrestecs();
                    break;
                case 6:
                    llistatPerAutor();
                    break;
                case 7:
                    mostrarLlibresPerAutor();
                    break;
                case 8:
                    executaProcediment();
                    break;
                case 9:
                    crearPrestec();
                    break;
                case 0:
                    System.out.println("Sortint del programa...");
                    break;
                default:
                    System.out.println("Opcio incorrecta.");
                    break;
            }

        } while (op != 0);
        sc.close();
    }

    public static void main(String[] args) {
        llegeixMenu();

    }
}
