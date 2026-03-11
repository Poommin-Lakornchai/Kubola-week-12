/*class Rational {
    int sed;
    int suan;
    public Rational(int a, int b) {
        sed = a;
        suan = b;
    }
    public double getReal() {
        return (double) sed / suan;
    }
    public Rational plus(Rational r) {
        Rational tmpR;
        int tmpSed,tmpSuan;
        if (suan == r.suan) {
            tmpSed = sed + r.sed;
            tmpR = new Rational(tmpSed,suan);
        }
        else {
            tmpSed = (sed * r.suan) + (r.sed * suan);
            tmpSuan = suan * r.suan;
            tmpR = new Rational(tmpSed,tmpSuan);
        }
        return tmpR;
    }
    public Rational sub(Rational r) {
        Rational tmpR;
        int tmpSed,tmpSuan;
        if (suan == r.suan) {
            tmpSed = sed - r.sed;
            tmpR = new Rational(tmpSed,suan);
        }
        else {
            tmpSed = (sed * r.suan) - (r.sed * suan);
            tmpSuan = suan * r.suan;
            tmpR = new Rational(tmpSed,tmpSuan);
        }
        return tmpR;
    }
    public String show() {
        return sed + "/" + suan;
    }

}


public class Lab12_3 {
    public static void main(String[] args) {
        Rational r1 = new Rational(2,3);
        double d1 = r1.getReal();
        System.out.println(r1.show() + " = " + d1);

        Rational r2 = new Rational(7,8);
        double d2 = r2.getReal();
        System.out.println(r2.show() + " = " + d2);

        Rational r3 = new Rational(4,5);
        double d3 = r3.getReal();
        System.out.println(r3.show() + " = " + d3);

        Rational r4 = r1.plus(r3);
        double d4 = r4.getReal();
        System.out.println(r4.show() + " or " + d4);

        Rational r5 = r4.plus(r2);
        double d5 = r5.getReal();
        System.out.println(r5.show() + " or " + d5);
    }
}*/
