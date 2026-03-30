package constants;

public class Methods {
    static Constants constants = new Constants();
// перенесли в Auth в запрос
    public static String sendingCodeOnPhone (){
        return constants.AUTH + "/" + constants.CONFIRMCODE;
    }
}
