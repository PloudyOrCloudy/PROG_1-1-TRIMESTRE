package ud3.ejercicios;

public class FusionTablas {
    public static int[] fusionOrdenada(int[] t1, int[] t2) {
        int[] fusionOrdenada = new int[t1.length + t2.length];
        for (int i = 0; i < fusionOrdenada.length; i++) {
            fusionOrdenada[i] = t1[i];
            fusionOrdenada[t1.length - 1] = t2[i];
        }
        return fusionOrdenada.sort;
    }
}