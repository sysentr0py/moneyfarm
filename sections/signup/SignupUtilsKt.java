package com.moneyfarm.sections.signup;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.FragmentKt;
import com.moneyfarm.MfApplication;
import com.moneyfarm.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SignupUtils.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"restartSignup", "", "Landroidx/fragment/app/Fragment;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SignupUtilsKt {
    public static final boolean restartSignup(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Context context = fragment.getContext();
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        MfApplication mfApplication = applicationContext instanceof MfApplication ? (MfApplication) applicationContext : null;
        if (mfApplication != null) {
            mfApplication.setPreSignupRoute(null);
        }
        return FragmentKt.findNavController(fragment).popBackStack(R.id.preSignupStartFragment, false);
    }
}
