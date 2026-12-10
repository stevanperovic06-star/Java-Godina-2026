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
    public KompleksniBroj saberi(KompleksniBroj a) {
        return new KompleksniBroj(realniDio + a.realniDio, imaginarniDio + a.imaginarniDio);
    }
    public KompleksniBroj oduzmi(KompleksniBroj a) {
        return new KompleksniBroj(realniDio - a.realniDio, imaginarniDio - a.imaginarniDio);
    }
    public KompleksniBroj pomnozi(KompleksniBroj a) {
        float re = realniDio * a.realniDio - imaginarniDio * a.imaginarniDio;
        float im = imaginarniDio * a.realniDio + realniDio * a.imaginarniDio;
        return new KompleksniBroj(re, im);
    }
    // (a+bj)/(c+dj) = ((ac+bd) + (bc-ad)j) / (c^2+d^2)
    public KompleksniBroj podijeli(KompleksniBroj a) {
        float imenilac = a.realniDio * a.realniDio + a.imaginarniDio * a.imaginarniDio;
        float re = (realniDio * a.realniDio + imaginarniDio * a.imaginarniDio) / imenilac;
        float im = (imaginarniDio * a.realniDio - realniDio * a.imaginarniDio) / imenilac;
        return new KompleksniBroj(re, im);
    }
}
