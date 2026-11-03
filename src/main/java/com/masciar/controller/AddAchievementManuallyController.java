package com.masciar.controller;

import com.masciar.app.Main;
import com.masciar.model.Game;
import com.masciar.service.AchievementService;
import com.masciar.service.GamesService;
import com.masciar.ui.AddAchievementManually;
import com.masciar.ui.MainWindow;
import com.masciar.util.DateUtils;

import java.util.Comparator;

public class AddAchievementManuallyController {
    private AddAchievementManually view;
    public AddAchievementManuallyController(MainWindow window) {
        view = new AddAchievementManually(window, true);

        view.setBtnAddSetListener(e -> add());

        fillComboBoxGames();

        view.pack();
        view.setVisible(true);
    }

    private void add() {
        String description = view.getDescription();

        if (description == null || description.isBlank()) {
            view.showError("Debes agregar una descripción");
            return;
        }

        try {
            GamesService gamesService = new GamesService();
            Game game = gamesService.findByName(view.getGameName());

            if (game == null) {
                view.showError("Debes seleccionar un juego");
                return;
            }
            
            AchievementService achievementService = new AchievementService();
            achievementService.add(game.getName(), game.getId(), description, DateUtils.getFormattedDateTime());

            view.dispose();
        } catch (Exception ex) {
            view.showError("Ocurrió un error al agregar el logro");
            ex.printStackTrace();
        }
    }

    private void fillComboBoxGames() {
        Main.gameRepository.games_list.sort(Comparator.comparing(Game::getName, String.CASE_INSENSITIVE_ORDER));
		for(Game game : Main.gameRepository.games_list) { 
			view.cbGameAddItem(game.getName());
		}
    }
}
