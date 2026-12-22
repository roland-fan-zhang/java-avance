package fr.uge.legoandbeer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

public final class LegoAndBeer {

  private LegoAndBeer() {}

  public static List<Article> readArticlesFromFile(Path path) throws IOException {
    Objects.requireNonNull(path);
    try (var lines = Files.lines(path)) {
      return lines
          .filter(s -> !s.isBlank())
          .map(Article::parseArticle).toList();
    }
  }

  public static void printReceipt(List<Article> articles) {
    Objects.requireNonNull(articles);
    var total = 0L;
    for (var article : articles) {
      total += switch (article) {
        case Lego(var quantity, var name) -> quantity * name.length() * 20L;
        case Beer(var quantity, var kind) when kind == BeerKind.BLONDE -> quantity;
        case Beer(var quantity, var _) -> quantity * 3L;
      };
    }
    IO.println("sum: " + total);
  }

  static void main(String[] args) {
    if (args.length != 1) {
      System.err.println("Usage: java LegoAndBeer articles.txt");
      System.exit(1);
    }
    try {
      printReceipt(readArticlesFromFile(Path.of(args[0])));
    } catch (IOException | IllegalArgumentException e) {
      System.err.println(e.getMessage());
      System.exit(1);
    }
  }
}
