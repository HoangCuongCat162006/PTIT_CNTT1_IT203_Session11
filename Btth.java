package Session11;

interface ISkill {
    void useUltimate(GameCharacter target);
}

abstract class GameCharacter {
    protected String name;
    protected int hp;
    protected int attackPower;
    static int count = 0;

    public GameCharacter(String name, int hp, int attackPower) {
        this.name = name;
        this.hp = hp;
        this.attackPower = attackPower;
        count++;
    }

    public abstract void attack(GameCharacter target);

    public void takeDamage(int amount) {
        hp -= amount;
        if (hp <= 0) {
            hp = 0;
            System.out.println(name + " đã bị hạ gục!");
        }
    }

    public void displayInfo() {
        System.out.println("Tên: " + name + " | HP: " + hp);
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }
}

class Warrior extends GameCharacter implements ISkill {
    private int armor;

    public Warrior(String name, int hp, int attackPower, int armor) {
        super(name, hp, attackPower);
        this.armor = armor;
    }

    @Override
    public void attack(GameCharacter target) {
        System.out.println("[Chiến binh] " + name + " tấn công " + target.getName() + "!");
        target.takeDamage(attackPower);
    }

    @Override
    public void useUltimate(GameCharacter target) {
        System.out.println(name + " dùng chiêu cuối Đấm ngàn cân lên " + target.getName() + "!");
        int dmg = attackPower * 2;
        target.takeDamage(dmg);
        int selfDmg = hp / 10;
        hp -= selfDmg;
        System.out.println("-> " + name + " tự mất " + selfDmg + " HP do gắng sức.");
    }

    @Override
    public void takeDamage(int amount) {
        int realDmg = amount - armor;
        if (realDmg < 0) realDmg = 0;
        hp -= realDmg;
        System.out.println(name + " nhận " + realDmg + " sát thương (giảm nhờ giáp).");
        if (hp <= 0) {
            hp = 0;
            System.out.println(name + " đã bị hạ gục!");
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("Tên: " + name + " | HP: " + hp + " | Giáp: " + armor);
    }
}

class Mage extends GameCharacter implements ISkill {
    private int mana;

    public Mage(String name, int hp, int attackPower, int mana) {
        super(name, hp, attackPower);
        this.mana = mana;
    }

    @Override
    public void attack(GameCharacter target) {
        if (mana >= 5) {
            System.out.println("[Pháp sư] " + name + " tung phép vào " + target.getName() + "!");
            mana -= 5;
            target.takeDamage(attackPower);
        } else {
            System.out.println("[Pháp sư] " + name + " hết mana, đánh thường!");
            target.takeDamage(attackPower / 2);
        }
    }

    @Override
    public void useUltimate(GameCharacter target) {
        System.out.println(name + " dùng chiêu cuối Hỏa Cầu lên " + target.getName() + "!");
        if (mana >= 50) {
            mana -= 50;
            int dmg = attackPower * 2;
            target.takeDamage(dmg);
            System.out.println("-> " + name + " tốn 50 mana để tung Hỏa Cầu!");
        } else {
            System.out.println("Không đủ mana để dùng chiêu cuối!");
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("Tên: " + name + " | HP: " + hp + " | Mana: " + mana);
    }
}

public class Btth {
    public static void main(String[] args) {

        System.out.println("- ARENA OF HEROES -");

        GameCharacter warrior = new Warrior("Yasuo", 500, 50, 20);
        GameCharacter mage = new Mage("Veigar", 350, 60, 200);

        GameCharacter goblin = new GameCharacter("Goblin", 100, 10) {
            @Override
            public void attack(GameCharacter target) {
                System.out.println("[Quái vật] Goblin (Anonymous Class) tấn công!");
                System.out.println("-> Goblin cắn trộm " + target.getName() + "... Gây 10 sát thương.");
                target.takeDamage(10);
            }
        };

        System.out.println("Đã khởi tạo " + GameCharacter.count + " nhân vật tham gia đấu trường.\n");

        warrior.attack(goblin);
        System.out.println();

        Mage mageCasted = (Mage) mage;
        mageCasted.useUltimate(warrior);
        System.out.println();

        goblin.attack(mage);
        System.out.println();

        System.out.println("- THÔNG SỐ SAU LƯỢT ĐẤU -");
        warrior.displayInfo();
        mage.displayInfo();
        goblin.displayInfo();
    }
}
