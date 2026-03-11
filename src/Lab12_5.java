/*class SesSuan {
    private int ses;
    private int suan;

    public int getSes() {
        return ses;
    }
    public void setSes(int s) {
        ses = s;
    }
    public int getSuan() {
        return suan;
    }
    public void setSuan(int s) {
        suan = s;
    }
    public double getResult() {
        return (double) ses / suan;
    }
    public String show() {
        return "["+ ses + "/" + suan + "]";
    }
    public SesSuan plus(SesSuan m) {
        SesSuan a = new SesSuan();

        a.setSuan(suan * m.getSuan());
        a.setSes(ses * m.getSuan() + suan * m.getSes());

        return a;
    }
}
class MixNumber {
    private int full;
    private SesSuan s;

    public MixNumber() {
        s = new SesSuan();
    }
    public int getFull() {
        return full;
    }
    public void setFull(int full) {
        this.full = full;
    }
    public SesSuan getSesSuan() {
        return s;
    }

    public void setSesSuan(SesSuan s) {
        this.s = s;
    }
    public void setSesSuan(int s1, int s2) {
        s.setSes(s1);
        s.setSuan(s2);
    }
    public SesSuan getWholeInSesSuan() {
        SesSuan a = new SesSuan();
        a.setSes(full * s.getSuan() + s.getSes());
        a.setSuan(s.getSuan());
        return a;
    }
    public double getWholeInValue() {
        return full + s.getResult();
    }
    public String show() {
        return full + s.show();
    }
}

public class Lab12_5 {
    public static void main(String[] args) {
        MixNumber m1,m2;
        SesSuan a,b;
        double x,y;

        m1 = new MixNumber();
        a = new SesSuan();

        m1.setFull(3);
        m1.setSesSuan(1, 2);

        x = m1.getFull() + ((double) m1.getSesSuan().getSes() / m1.getSesSuan().getSuan());

        a.setSes(m1.getFull() * m1.getSesSuan().getSuan() + m1.getSesSuan().getSes());
        a.setSuan(m1.getSesSuan().getSuan());

        m2 = new MixNumber();
        b = new SesSuan();

        m2.setFull(5);
        m2.setSesSuan(3, 4);

        y = m2.getFull() + ((double) m2.getSesSuan().getSes() / m2.getSesSuan().getSuan());

        b.setSes(m2.getFull() * m2.getSesSuan().getSuan() + m2.getSesSuan().getSes());
        b.setSuan(m2.getSesSuan().getSuan());

        System.out.println(m1.show() + " = " + m1.getWholeInSesSuan().show() + " = "+ x);
        System.out.println(m2.show() + " = " + m2.getWholeInSesSuan().show() + " = "+ y);
    }
}*/
