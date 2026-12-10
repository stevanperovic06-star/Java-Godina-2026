// isto kao prosle nedelje, samo su dodate staticke metode za operacije
public class KompleksniBroj {
    private float realniDio;
    private float imaginarniDio;
    public KompleksniBroj() {
        realniDio = 0;
        imaginarniDio = 0;
    }
    public KompleksniBroj(float realniDio, float imaginarniDio) {
        this.realniDio = realniDio;
        this.imaginarniDio = imaginarniDio;
    }
    public float dajRealni() {
        return realniDio;
    }
    public float dajImaginarni() {
        return imaginarniDio;
    }
    public void postaviRealniDio(float realniDio) {
        this.realniDio = realniDio;
    }
    public void postaviImaginarniDio(float imaginarniDio) {
        this.imaginarniDio = imaginarniDio;
    }
    public String dajBroj() {
        return realniDio + " + j(" + imaginarniDio + ")";
    }
    public float modulBroja() {
        return (float) Math.sqrt(realniDio * realniDio + imaginarniDio * imaginarniDio);
    }
    public static float modulBroja(KompleksniBroj a) {
        return (float) Math.sqrt(a.realniDio * a.realniDio + a.imaginarniDio * a.imaginarniDio);
    }
    public static KompleksniBroj sabiranje(KompleksniBroj a, KompleksniBroj b) {
        return new KompleksniBroj(a.realniDio + b.realniDio, a.imaginarniDio + b.imaginarniDio);
    }
    public static KompleksniBroj oduzimanje(KompleksniBroj a, KompleksniBroj b) {
        return new KompleksniBroj(a.realniDio - b.realniDio, a.imaginarniDio - b.imaginarniDio);
    }
    public static KompleksniBroj mnozenje(KompleksniBroj a, KompleksniBroj b) {
        float re = a.realniDio * b.realniDio - a.imaginarniDio * b.imaginarniDio;
        float im = a.imaginarniDio * b.realniDio + a.realniDio * b.imaginarniDio;
        return new KompleksniBroj(re, im);
    }
    public static KompleksniBroj dijeljenje(KompleksniBroj a, KompleksniBroj b) {
        float imenilac = b.realniDio * b.realniDio + b.imaginarniDio * b.imaginarniDio;
        float re = (a.realniDio * b.realniDio + a.imaginarniDio * b.imaginarniDio) / imenilac;
        float im = (a.imaginarniDio * b.realniDio - a.realniDio * b.imaginarniDio) / imenilac;
        return new KompleksniBroj(re, im);
    }
}
