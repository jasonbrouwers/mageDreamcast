
package mage.deck;

import mage.cards.decks.Constructed;
import mage.cards.decks.Deck;
import mage.cards.decks.DeckValidatorErrorType;


/**
 *
 * @author Jason
 */
public class Dreamcast extends Constructed {

    private int maxDeckSize = 80;

    public Dreamcast() {
        super("Constructed - Dreamcast Format");
        setCodes.add(mage.sets.SegaDreamcastCards.getInstance().getCode());
        setCodes.add(mage.sets.ClassicSixthEdition.getInstance().getCode());
        singleCards.add("Swords to Plowshares");

        singleCards.add("Bad Moon");
        singleCards.add("Death Pits of Rath");
        singleCards.add("Tradewind Rider");
        singleCards.add("Icy Manipulator");
        singleCards.add("Mox Diamond");
        singleCards.add("Nevinyrral's Disk");
        singleCards.add("Winter Orb");
        singleCards.add("Thawing Glaciers");

        banned.remove("Crusade");
        banned.remove("Pradesh Gypsies");

    }

    @Override
    public int getDeckMinSize() {
        return 40;
    }

    @Override
    public int getSideboardMinSize() {
        return 0;
    }

    @Override
    public boolean validate(Deck deck) {
        boolean valid = super.validate(deck);

        if (deck.getMaindeckCards().size() < getDeckMinSize()) {
            addError(DeckValidatorErrorType.DECK_SIZE, "Deck", "Must contain at least" + getDeckMinSize() + " cards : has " + (deck.getMaindeckCards().size() + deck.getSideboard().size()) + " cards");
            valid = false;
        } 
        if (deck.getMaindeckCards().size() > maxDeckSize) {
            addError(DeckValidatorErrorType.DECK_SIZE, "Deck", "Must contain less than" + maxDeckSize + " cards : has " + (deck.getMaindeckCards().size() + deck.getSideboard().size()) + " cards");
            valid = false;
        } 
        if (!deck.getSideboard().isEmpty()) {
            addError(DeckValidatorErrorType.DECK_SIZE, "Deck","No sideboard is allowed");
            valid = false;
        }
    return valid;
    }
}
