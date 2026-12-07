package week01.day1128;

public class Test2 {
    public static void main(String[] args) {
        /*
    我方：叉子                对方：长手
    攻击：220                 攻击：210
    防御：85                  防御：80
    血量：1012.5              血量：1223.3
    技能加成： 1.2            技能加成： 1.3

    技能造成伤害的公式：攻击力 * 技能加成 - 对方防御力
    普攻造成伤害的公式：攻击力 - 对方防御力

    计算：
        我方第一次进行普通攻击，造成多少伤害，对方还剩多少血量？
        我方第二次进行技能攻击，造成多少伤害，对方还剩多少血量？

    规则：经常发生改变的数据，用变量记录
        */

        int myattack = 220;
        int mydefense = 85;
        double myhealth = 1012.5;
        double myskill = 1.2;

        int attack = 210;
        int defense = 80;
        double health = 1223.3;
        double skill = 1.3;

        double round1= myattack - defense;
        double round2= myattack * myskill - defense;

        double blood= health - round1;
        System.out.println("我方第一次普通攻击，造成" + round1 + "伤害，对方还剩" + blood + "血量");
        blood= blood - round2;
        System.out.println("我方第二次技能攻击，造成" + round2 + "伤害，对方还剩" + blood+ "血量");

    }
}
