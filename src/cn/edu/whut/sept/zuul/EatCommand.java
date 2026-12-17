package cn.edu.whut.sept.zuul;

/**
 * 进食命令，玩家可以吃掉背包中的魔法饼干来提升负重上限。
 *
 * @author TCX
 * @version 1.0
 */
public class EatCommand extends Command
{
    /** 吃掉魔法饼干后增加的负重上限。 */
    private static final int COOKIE_BONUS = 5;

    /**
     * 创建进食命令。
     *
     * @param secondWord 要吃掉的食物名称
     */
    public EatCommand(String secondWord)
    {
        super(secondWord);
    }

    /**
     * 执行进食操作。未指定食物、食物不是魔法饼干或背包中没有该食物时打印提示，
     * 否则吃掉魔法饼干并增加玩家的负重上限。
     *
     * @param game 当前游戏对象
     * @return 始终返回 true，游戏继续运行
     */
    @Override
    public boolean execute(Game game)
    {
        if (!hasSecondWord()) {
            System.out.println("Eat what?");
            return true;
        }

        Player player = game.getPlayer();
        String itemName = getSecondWord();

        if (!"cookie".equals(itemName)) {
            System.out.println("You can't eat " + itemName + ".");
            return true;
        }
        if (!player.hasItem(itemName)) {
            System.out.println("You don't have " + itemName + ".");
            return true;
        }

        player.removeItem(itemName);
        player.increaseMaxWeight(COOKIE_BONUS);
        System.out.println("You ate the magic cookie. Your carrying capacity is now "
                + player.getMaxWeight() + ".");
        return true;
    }
}
