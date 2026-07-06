package wafiqi_penjualan;

public class akun {
    private static String userLogin = "";
    private static String idKasir = "";

    public static void setUserLogin(String user) {
        userLogin = user;
    }
    public static String getUserLogin() {
        return userLogin;
    }

    public static void setIdKasir(String id) {
        idKasir = id;
    }
    public static String getIdKasir() {
        return idKasir;
    }
}
