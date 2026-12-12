package net.kdt.pojavlaunch.fragments;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.kdt.mcgui.mcVersionSpinner;

import net.kdt.pojavlaunch.R;
import net.kdt.pojavlaunch.Tools;
import net.kdt.pojavlaunch.extra.ExtraConstants;
import net.kdt.pojavlaunch.extra.ExtraCore;
import net.kdt.pojavlaunch.instances.Instance;
import net.kdt.pojavlaunch.instances.Instances;
import net.kdt.pojavlaunch.utils.jre.GameRunner;

import java.io.File;

public class MainMenuFragment extends Fragment {
    public static final String TAG = "MainMenuFragment";

    private mcVersionSpinner mVersionSpinner;

    public MainMenuFragment() {
        super(R.layout.fragment_launcher);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        ImageButton editProfileButton = view.findViewById(R.id.edit_profile_button);
        Button playButton = view.findViewById(R.id.play_button);

        mVersionSpinner = view.findViewById(R.id.mc_version_spinner);

        view.findViewById(R.id.noir_popular_versions_card)
                .setOnClickListener(v -> mVersionSpinner.performClick());

        view.findViewById(R.id.noir_popular_mods_card)
                .setOnClickListener(v -> Tools.swapFragment(requireActivity(),
                        SearchModFragment.class, SearchModFragment.TAG, null));

        editProfileButton.setOnClickListener(v ->
                mVersionSpinner.openProfileEditor(requireActivity()));

        playButton.setOnClickListener(v -> {
            Instance instance = Instances.loadSelectedInstance();

            if (instance == null) {
                android.widget.Toast.makeText(requireContext(),
                        R.string.no_instance, android.widget.Toast.LENGTH_LONG).show();
                return;
            }

            File gameDirectory = instance.getGameDirectory();

            if (GameRunner.hasVkMod(gameDirectory)) {
                new AlertDialog.Builder(requireContext())
                        .setTitle(R.string.vk_mod_title)
                        .setMessage(R.string.vk_mod_message)
                        .setPositiveButton(R.string.continue_button, (d, w) ->
                                ExtraCore.setValue(ExtraConstants.LAUNCH_GAME, true))
                        .show();

            } else if (GameRunner.hasReplay(gameDirectory)
                    && GameRunner.hasFfmpeg(requireContext())) {
                new AlertDialog.Builder(requireContext())
                        .setTitle(R.string.no_ffmpeg_title)
                        .setMessage(R.string.no_ffmpeg_message)
                        .setPositiveButton(R.string.install_button, (d, w) ->
                                Tools.openURL(requireActivity(),
                                        "https://github.com/MojoLauncher/FFmpegPlugin/releases"))
                        .setNegativeButton(R.string.continue_button, (d, w) ->
                                ExtraCore.setValue(ExtraConstants.LAUNCH_GAME, true))
                        .show();

            } else {
                ExtraCore.setValue(ExtraConstants.LAUNCH_GAME, true);
            }
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        ExtraCore.setValue(ExtraConstants.REFRESH_ACCOUNT_SPINNER, true);
    }
}
