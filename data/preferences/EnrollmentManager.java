package com.moneyfarm.data.preferences;

import android.content.SharedPreferences;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.guardian.sdk.Enrollment;
import com.moneyfarm.data.network.model.ParcelableEnrollment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EnrollmentManager.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0006\u0010\u000b\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/data/preferences/EnrollmentManager;", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "setEnrollmentData", "", "data", "Lcom/auth0/android/guardian/sdk/Enrollment;", "getEnrollmentData", "removeEnrollmentData", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class EnrollmentManager {
    public static final String SH_PREF_MFA_ENROLLMENT_DATA = "SH_PREF_MFA_ENROLLMENT_DATA";
    private final SharedPreferences sharedPreferences;

    public EnrollmentManager(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setEnrollmentData(Enrollment data) {
        if (data != null) {
            this.sharedPreferences.edit().putString(SH_PREF_MFA_ENROLLMENT_DATA, new ParcelableEnrollment(data).toJSON()).apply();
        }
    }

    public final Enrollment getEnrollmentData() {
        ParcelableEnrollment fromJSON;
        String string = this.sharedPreferences.getString(SH_PREF_MFA_ENROLLMENT_DATA, null);
        if (string == null || (fromJSON = ParcelableEnrollment.INSTANCE.fromJSON(string)) == null) {
            return null;
        }
        return fromJSON;
    }

    public final void removeEnrollmentData() {
        this.sharedPreferences.edit().remove(SH_PREF_MFA_ENROLLMENT_DATA).apply();
    }
}
