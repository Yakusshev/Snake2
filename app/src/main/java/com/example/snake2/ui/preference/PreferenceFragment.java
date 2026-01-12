package com.example.snake2.ui.preference;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.preference.PreferenceFragmentCompat;

import com.example.domain.config.ConfigKt;
import com.example.snake2.R;

public class PreferenceFragment extends PreferenceFragmentCompat implements SharedPreferences.OnSharedPreferenceChangeListener {

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.root_preferences, rootKey);
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getPreferenceScreen().getSharedPreferences() != null) {
            getPreferenceScreen().getSharedPreferences().registerOnSharedPreferenceChangeListener(this);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (getPreferenceScreen().getSharedPreferences() != null) {
            getPreferenceScreen().getSharedPreferences().unregisterOnSharedPreferenceChangeListener(this);
        }
    }

    @Override
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
        if (getActivity() == null) {
            return;
        }

        if (key.equals(getActivity().getString(R.string.glow_key))) {
            ConfigKt.GLOW = sharedPreferences.getBoolean(key, false);
        } else if (key.equals(getActivity().getString(R.string.snake_length_key))) {
            ConfigKt.START_SNAKE_LENGTH = sharedPreferences.getInt(key, ConfigKt.START_SNAKE_LENGTH_DEFAULT);
        }
    }
}
