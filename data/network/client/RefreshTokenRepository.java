package com.moneyfarm.data.network.client;

import android.content.SharedPreferences;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RefreshTokenRepository.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0006\u0010\u000b\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/data/network/client/RefreshTokenRepository;", "", "mSharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "storeRefreshToken", "", "refreshToken", "", "getRefreshToken", "removeRefreshToken", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class RefreshTokenRepository {
    public static final String SH_PREF_REFRESH_TOKEN = "refresh_token";
    private final SharedPreferences mSharedPreferences;

    public RefreshTokenRepository(SharedPreferences mSharedPreferences) {
        Intrinsics.checkNotNullParameter(mSharedPreferences, "mSharedPreferences");
        this.mSharedPreferences = mSharedPreferences;
    }

    public final void storeRefreshToken(String refreshToken) {
        this.mSharedPreferences.edit().putString("refresh_token", refreshToken).apply();
    }

    public final String getRefreshToken() {
        return this.mSharedPreferences.getString("refresh_token", null);
    }

    public final void removeRefreshToken() {
        this.mSharedPreferences.edit().remove("refresh_token").apply();
    }
}
