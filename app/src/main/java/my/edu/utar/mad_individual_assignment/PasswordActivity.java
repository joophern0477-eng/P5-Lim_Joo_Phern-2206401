package my.edu.utar.mad_individual_assignment;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PasswordActivity extends AppCompatActivity {
    private EditText editSite, editUser, editPass, editExtra;
    private Button btnSave, btnDelete;
    private PasswordDatabase dbHelper;
    private PasswordEntry currentEntry;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getSupportActionBar() != null) getSupportActionBar().hide();
        setContentView(R.layout.activity_password);

        editSite = findViewById(R.id.editSite);
        editUser = findViewById(R.id.editUser);
        editPass = findViewById(R.id.editPass);
        editExtra = findViewById(R.id.editExtra);
        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);

        dbHelper = new PasswordDatabase(this);

        if (getIntent().hasExtra("ENTRY")) {
            currentEntry = (PasswordEntry) getIntent().getSerializableExtra("ENTRY");
            editSite.setText(currentEntry.getSiteName());
            editUser.setText(currentEntry.getUsername());
            editPass.setText(currentEntry.getPassword());
            editExtra.setText(currentEntry.getExtraInfo());
            btnDelete.setVisibility(View.VISIBLE);
        }

        btnSave.setOnClickListener(v -> saveEntry());
        btnDelete.setOnClickListener(v -> deleteEntry());
    }

    private void saveEntry() {
        String site = editSite.getText().toString().trim();
        String user = editUser.getText().toString().trim();
        String pass = editPass.getText().toString().trim();
        String extra = editExtra.getText().toString().trim();

        if (site.isEmpty() || user.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Site, User, and Pass are required", Toast.LENGTH_SHORT).show();
            return;
        }

        if (currentEntry == null) {
            dbHelper.addEntry(site, user, pass, extra);
        } else {
            dbHelper.updateEntry(currentEntry.getId(), site, user, pass, extra);
        }
        finish();
    }

    private void deleteEntry() {
        if (currentEntry != null) {
            dbHelper.deleteEntry(currentEntry.getId());
            finish();
        }
    }
}