package cn.edu.njupt.abstractdemo2;

public abstract class DingWang {
    public final void write() {
        writeZwjieshao();
        System.out.println("我是很帅，我有烟瘾。");
        writeCy();
    }

    public abstract void writeZwjieshao();
    public abstract void writeCy();
}
