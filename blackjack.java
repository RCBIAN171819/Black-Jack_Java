import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class BlackjackGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Blackjack!");

        // Create deck and shuffle
        Deck deck = new Deck();
        deck.shuffle();

        // Create players
        Player player = new Player();
        Dealer dealer = new Dealer();

        // Place initial bets
        System.out.println("Place your bet:");
        int bet = scanner.nextInt();
        scanner.nextLine(); // Consume newline character

        // Initial deal
        player.addCard(deck.drawCard());
        dealer.addCard(deck.drawCard());
        player.addCard(deck.drawCard());
        dealer.addCard(deck.drawCard());

        System.out.println("Your cards: " + player.showHand());
        System.out.println("Dealer's visible card: " + dealer.showVisibleCard());

        // Check for player's natural blackjack
        if (player.getHandValue() == 21) {
            System.out.println("Blackjack! You win " + (int)(bet * 1.5) + " chips.");
            scanner.close();
            return;
        }

        // Player's turn
        while (true) {
            System.out.println("Do you want to hit or stay?");
            String choice = scanner.nextLine().toLowerCase();
            if (choice.equals("hit")) {
                player.addCard(deck.drawCard());
                System.out.println("Your cards: " + player.showHand());
                if (player.getHandValue() > 21) {
                    System.out.println("Bust! You lose " + bet + " chips.");
                    scanner.close();
                    return;
                }
            } else if (choice.equals("stay")) {
                break;
            }
        }

        // Dealer's turn
        while (dealer.getHandValue() < 17) {
            dealer.addCard(deck.drawCard());
        }

        System.out.println("Dealer's cards: " + dealer.showHand());

        // Determine winner
        if (dealer.getHandValue() > 21 || player.getHandValue() > dealer.getHandValue()) {
            System.out.println("You win " + bet + " chips.");
        } else if (player.getHandValue() < dealer.getHandValue()) {
            System.out.println("Dealer wins. You lose " + bet + " chips.");
        } else {
            System.out.println("It's a draw. You get back your bet.");
        }

        scanner.close();
    }
}

class Deck {
    private ArrayList<Card> cards;

    public Deck() {
        cards = new ArrayList<>();
        for (int i = 1; i <= 13; i++) {
            for (int j = 0; j < 4; j++) {
                cards.add(new Card(i));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public Card drawCard() {
        return cards.remove(0);
    }
}

class Card {
    private int value;

    public Card(int value) {
        this.value = value;
    }

    public int getValue() {
        if (value > 10) {
            return 10;
        }
        return value;
    }

    public String toString() {
        if (value == 1) {
            return "A";
        } else if (value == 11) {
            return "J";
        } else if (value == 12) {
            return "Q";
        } else if (value == 13) {
            return "K";
        } else {
            return Integer.toString(value);
        }
    }
}

class Player {
    protected ArrayList<Card> hand;

    public Player() {
        hand = new ArrayList<>();
    }

    public void addCard(Card card) {
        hand.add(card);
    }

    public int getHandValue() {
        int value = 0;
        int numAces = 0;
        for (Card card : hand) {
            value += card.getValue();
            if (card.getValue() == 1) {
                numAces++;
            }
        }
        while (value <= 11 && numAces > 0) {
            value += 10;
            numAces--;
        }
        return value;
    }

    public String showHand() {
        StringBuilder sb = new StringBuilder();
        for (Card card : hand) {
            sb.append(card.toString()).append(" ");
        }
        return sb.toString().trim();
    }
}

class Dealer extends Player {
    public String showVisibleCard() {
        return hand.get(0).toString();
    }
}
