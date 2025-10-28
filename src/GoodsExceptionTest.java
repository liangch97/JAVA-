class DangerException extends Exception {
    public void toShow() {
        System.out.println("属于危险品");
    }
}

class Machine {
    public void checkBag(Goods goods) throws DangerException {
        if (goods.getDanger()) {
            throw new DangerException();
        }
    }
}

class Goods {
    private boolean isDanger;
    private String name;

    public void setDanger(boolean b) {
        isDanger = b;
    }

    public boolean getDanger() {
        return isDanger;
    }

    public void setName(String n) {
        name = n;
    }

    public String getName() {
        return name;
    }
}

public class GoodsExceptionTest {
    public static void main(String[] args) {
        String[] names = {"苹果", "炸药", "西服", "硫酸", "手表", "黄磷"};
        boolean[] dangerFlags = {false, true, false, true, false, true};

        Goods[] goodsList = new Goods[names.length];
        for (int i = 0; i < names.length; i++) {
            Goods goods = new Goods();
            goods.setName(names[i]);
            goods.setDanger(dangerFlags[i]);
            goodsList[i] = goods;
        }

        Machine machine = new Machine();
        for (Goods goods : goodsList) {
            try {
                machine.checkBag(goods);
                System.out.println(goods.getName() + " 检查通过！");
            } catch (DangerException e) {
                e.toShow();
                System.out.println(goods.getName() + " 被禁止！");
            }
        }
    }
}
