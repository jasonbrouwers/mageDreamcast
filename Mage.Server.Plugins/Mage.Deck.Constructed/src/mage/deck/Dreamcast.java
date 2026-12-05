
package mage.deck;

import mage.cards.decks.Constructed;

/**
 *
 * @author Jason
 */
public class Dreamcast extends Constructed {

    public Dreamcast() {
        super("Constructed - Dreamcast Format");
        setCodes.add(mage.sets.SegaDreamcastCards.getInstance().getCode());
        setCodes.add(mage.sets.ClassicSixthEdition.getInstance().getCode());
    }
}
