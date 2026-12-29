package com.apkaja.splitbill;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * Split Bill & Patungan - APK Aja (com.apkaja.splitbill)
 * Bayar bareng: total, diskon %, service %, pajak % (mis. PB1 10%), jumlah orang, bulatkan ke atas 1.000.
 * Urutan: diskon -> service -> pajak. Tanpa iklan, tanpa izin.
 */
public class MainActivity extends Activity {

    private static final int BG = 0xFF1C1008;
    private static final int CARD = 0xFF2E1C12;
    private static final int ACCENT = 0xFFF08A3C;
    private static final int GOLD = 0xFFFFD166;
    private static final int TEXT = 0xFFFFF6EC;
    private static final int MUTED = 0xFFCDAF9B;
    private static final int DARK = 0xFF2B1405;

    private final DecimalFormat f0 = df("#,##0");

    private SharedPreferences prefs;
    private boolean roundUp = true;
    private EditText inTotal, inPeople, inDisc, inSvc, inTax;
    private TextView btnRound, tvBig, tvDetail;

    private static DecimalFormat df(String pattern) {
        DecimalFormatSymbols s = new DecimalFormatSymbols(new Locale("id", "ID"));
        s.setGroupingSeparator('.');
        s.setDecimalSeparator(',');
        return new DecimalFormat(pattern, s);
    }

    private int dp(float v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }

    private GradientDrawable round(int fill, int stroke, float r) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setColor(fill);
        g.setCornerRadius(dp(r));
        if (stroke != 0) g.setStroke(dp(1.2f), stroke);
        return g;
    }

    private TextView label(String s, int color, float size, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextColor(color);
        t.setTextSize(size);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    private EditText num(String hint, String value) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setText(value);
        e.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        e.setTextColor(TEXT);
        e.setHintTextColor(0xFF9C7F6C);
        e.setTextSize(17);
        e.setGravity(Gravity.CENTER);
        e.setSingleLine(true);
        e.setBackground(round(0xFF241309, 0x55F08A3C, 12));
        e.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(52)));
        return e;
    }

    private void field(LinearLayout parent, String label, EditText e) {
        TextView t = label(label, MUTED, 12, false);
        LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        tlp.topMargin = dp(12);
        parent.addView(t, tlp);
        LinearLayout.LayoutParams elp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        elp.topMargin = dp(6);
        parent.addView(e, elp);
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        prefs = getSharedPreferences("splitbill", MODE_PRIVATE);
        roundUp = prefs.getBoolean("round", true);

        ScrollView sv = new ScrollView(this);
        sv.setBackgroundColor(BG);
        sv.setFillViewport(true);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(28), dp(20), dp(24));
        sv.addView(root);

        root.addView(label("Split Bill & Patungan", GOLD, 23, true));
        root.addView(label("Total + diskon + service + pajak (PB1) dibagi rata", MUTED, 12, false));

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(round(CARD, 0, 22));
        card.setPadding(dp(16), dp(14), dp(16), dp(18));
        LinearLayout.LayoutParams clp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        clp.topMargin = dp(18);
        root.addView(card, clp);

        inTotal = num("Contoh: 450000", prefs.getString("total", ""));
        field(card, "Total bill sebelum pajak (Rp)", inTotal);

        LinearLayout rowA = new LinearLayout(this);
        rowA.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams ralp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        ralp.topMargin = dp(12);
        card.addView(rowA, ralp);

        LinearLayout colA = new LinearLayout(this);
        colA.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams calp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1);
        calp.rightMargin = dp(5);
        rowA.addView(colA, calp);
        colA.addView(label("Jumlah orang", MUTED, 12, false));
        inPeople = num("2", prefs.getString("people", ""));
        LinearLayout.LayoutParams iplp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        iplp.topMargin = dp(6);
        colA.addView(inPeople, iplp);

        LinearLayout colB = new LinearLayout(this);
        colB.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams cblp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1);
        cblp.leftMargin = dp(5);
        rowA.addView(colB, cblp);
        colB.addView(label("Diskon (%)", MUTED, 12, false));
        inDisc = num("0", prefs.getString("disc", "0"));
        LinearLayout.LayoutParams dplp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dplp.topMargin = dp(6);
        colB.addView(inDisc, dplp);

        LinearLayout rowB = new LinearLayout(this);
        rowB.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams rblp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rblp.topMargin = dp(12);
        card.addView(rowB, rblp);

        LinearLayout colC = new LinearLayout(this);
        colC.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams cclp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1);
        cclp.rightMargin = dp(5);
        rowB.addView(colC, cclp);
        colC.addView(label("Service (%)", MUTED, 12, false));
        inSvc = num("0", prefs.getString("svc", "0"));
        LinearLayout.LayoutParams splp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        splp.topMargin = dp(6);
        colC.addView(inSvc, splp);

        LinearLayout colD = new LinearLayout(this);
        colD.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams cdlp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1);
        cdlp.leftMargin = dp(5);
        rowB.addView(colD, cdlp);
        colD.addView(label("Pajak / PB1 (%)", MUTED, 12, false));
        inTax = num("10", prefs.getString("tax", "10"));
        LinearLayout.LayoutParams txlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        txlp.topMargin = dp(6);
        colD.addView(inTax, txlp);

        btnRound = label("", TEXT, 14, true);
        btnRound.setGravity(Gravity.CENTER);
        btnRound.setClickable(true);
        btnRound.setPadding(dp(8), dp(12), dp(8), dp(12));
        LinearLayout.LayoutParams bl2lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        bl2lp.topMargin = dp(14);
        card.addView(btnRound, bl2lp);
        btnRound.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { roundUp = !roundUp; paint(); } });

        TextView btn = label("Hitung Split Bill", DARK, 17, true);
        btn.setGravity(Gravity.CENTER);
        btn.setBackground(round(ACCENT, 0, 16));
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54));
        blp.topMargin = dp(16);
        card.addView(btn, blp);
        btn.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { hitung(); } });

        LinearLayout res = new LinearLayout(this);
        res.setOrientation(LinearLayout.VERTICAL);
        res.setBackground(round(0xFF241309, 0x55F08A3C, 22));
        res.setPadding(dp(16), dp(16), dp(16), dp(16));
        LinearLayout.LayoutParams rlp2 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rlp2.topMargin = dp(16);
        root.addView(res, rlp2);
        res.addView(label("Hasil", GOLD, 12, true));
        tvBig = label("\u2014", TEXT, 20, true);
        LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        tlp.topMargin = dp(4);
        res.addView(tvBig, tlp);
        tvDetail = label("Isi total bill dan jumlah orang, lalu tekan Hitung Split Bill.", MUTED, 14, false);
        tvDetail.setLineSpacing(dp(3), 1f);
        LinearLayout.LayoutParams tdlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        tdlp.topMargin = dp(8);
        res.addView(tvDetail, tdlp);

        LinearLayout note = new LinearLayout(this);
        note.setOrientation(LinearLayout.VERTICAL);
        note.setBackground(round(CARD, 0, 18));
        note.setPadding(dp(16), dp(14), dp(16), dp(14));
        LinearLayout.LayoutParams nlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        nlp.topMargin = dp(14);
        root.addView(note, nlp);
        note.addView(label("Cara hitung", TEXT, 14, true));
        TextView n1 = label("\u2022 Diskon dihitung dari total, lalu service dari harga setelah diskon, lalu pajak (PB1 10%) dari harga setelah diskon + service.\n"
                + "\u2022 Total akhir = harga setelah diskon + service + pajak.\n"
                + "\u2022 Bila \u201cbulatkan ke atas\u201d aktif, bagian tiap orang dibulatkan ke atas ke 1.000 terdekat agar tidak ada yang menombok.\n"
                + "\u2022 Beberapa restoran menghitung service dan pajak dari harga awal; samakan dulu dengan struk kasir.", MUTED, 12.5f, false);
        n1.setLineSpacing(dp(3), 1f);
        LinearLayout.LayoutParams n1lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        n1lp.topMargin = dp(6);
        note.addView(n1, n1lp);

        TextView footer = label("APK Aja \u2022 apkaja.com \u2022 v1.0.0", 0xFF8A6A55, 11, false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams flp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        flp.topMargin = dp(18);
        root.addView(footer, flp);

        setContentView(sv);
        paint();
        if (prefs.getString("total", "").length() > 0 && prefs.getString("people", "").length() > 0) hitung();
    }

    private void paint() {
        btnRound.setText(roundUp ? "\u2713 Bulatkan ke atas ke 1.000 (aktif)" : "Bulatkan ke atas ke 1.000 (nonaktif)");
        btnRound.setBackground(round(roundUp ? 0x33F08A3C : 0xFF241309, 0x55F08A3C, 12));
        btnRound.setTextColor(roundUp ? TEXT : MUTED);
    }

    private static double parse(String s, double def) {
        s = s.trim();
        if (s.isEmpty()) return def;
        try {
            return Double.parseDouble(s.replace(',', '.'));
        } catch (NumberFormatException e) {
            return Double.NaN;
        }
    }

    private void hitung() {
        double total = parse(inTotal.getText().toString(), Double.NaN);
        double people = parse(inPeople.getText().toString(), Double.NaN);
        double disc = parse(inDisc.getText().toString(), 0);
        double svc = parse(inSvc.getText().toString(), 0);
        double tax = parse(inTax.getText().toString(), 10);

        if (Double.isNaN(total) || total <= 0) {
            err("Masukkan total bill berupa angka. Contoh: 450000");
            return;
        }
        if (total > 1e13) {
            err("Total bill terlalu besar. Periksa kembali angka.");
            return;
        }
        if (Double.isNaN(people) || people < 1 || people > 100 || people != Math.floor(people)) {
            err("Jumlah orang harus bilangan bulat 1\u2013100. Contoh: 4");
            return;
        }
        if (Double.isNaN(disc) || disc < 0 || disc > 100) {
            err("Diskon harus 0\u2013100 (%). Contoh: 10 atau 12,5");
            return;
        }
        if (Double.isNaN(svc) || svc < 0 || svc > 50) {
            err("Service harus 0\u201350 (%). Contoh: 5");
            return;
        }
        if (Double.isNaN(tax) || tax < 0 || tax > 50) {
            err("Pajak/PB1 harus 0\u201350 (%). Contoh: 10");
            return;
        }

        prefs.edit().putString("total", inTotal.getText().toString().trim())
                .putString("people", inPeople.getText().toString().trim())
                .putString("disc", inDisc.getText().toString().trim())
                .putString("svc", inSvc.getText().toString().trim())
                .putString("tax", inTax.getText().toString().trim())
                .putBoolean("round", roundUp).apply();

        double discRp = total * disc / 100.0;
        double afterDisc = total - discRp;
        double svcRp = afterDisc * svc / 100.0;
        double taxRp = (afterDisc + svcRp) * tax / 100.0;
        double grand = afterDisc + svcRp + taxRp;
        double per = grand / people;
        long perInt = (long) Math.ceil(per);
        if (roundUp) perInt = (long) Math.ceil(per / 1000.0) * 1000L;
        long tagih = perInt * (long) people;

        tvBig.setText("Rp " + f0.format(perInt) + " / orang");
        StringBuilder sb = new StringBuilder();
        sb.append("Total bill: Rp ").append(f0.format(Math.round(total))).append("\n");
        if (disc > 0) sb.append("Diskon ").append(trim(disc)).append("%: \u2212Rp ").append(f0.format(Math.round(discRp))).append("\n");
        sb.append("Setelah diskon: Rp ").append(f0.format(Math.round(afterDisc))).append("\n");
        if (svc > 0) sb.append("Service ").append(trim(svc)).append("%: Rp ").append(f0.format(Math.round(svcRp))).append("\n");
        if (tax > 0) sb.append("Pajak ").append(trim(tax)).append("%: Rp ").append(f0.format(Math.round(taxRp))).append("\n");
        sb.append("Total akhir: Rp ").append(f0.format(Math.round(grand))).append("\n");
        sb.append("Dibagi ").append((long) people).append(" orang: Rp ").append(f0.format(perInt)).append(" per orang");
        if (roundUp) {
            sb.append("\nTotal ditagih: Rp ").append(f0.format(tagih));
            long lebih = tagih - Math.round(grand);
            if (lebih > 0) sb.append(" ( lebih Rp ").append(f0.format(lebih)).append(" dari total akhir )");
            else sb.append(" ( pas )");
        } else {
            sb.append(" (dibulatkan ke rupiah penuh)");
        }
        tvDetail.setText(sb.toString());
    }

    private static String trim(double v) {
        if (v == Math.floor(v)) return String.valueOf((long) v);
        return String.valueOf(v).replace('.', ',');
    }

    private void err(String msg) {
        tvBig.setText("Periksa isian");
        tvDetail.setText(msg);
    }
}