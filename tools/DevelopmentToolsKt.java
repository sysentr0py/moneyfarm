package com.moneyfarm.tools;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.preference.PreferenceManager;
import com.moneyfarm.IConstantsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevelopmentTools.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0002\u0010\u0005\u001a\u001f\u0010\u0006\u001a\u00020\u00012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0002\u0010\u0005\u001a\u0006\u0010\u0007\u001a\u00020\u0001\u001a\u0010\u0010\b\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\n\u001a\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\n\u001a\u0010\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\n\u001a\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000f"}, d2 = {"isFlavor", "", "flavors", "", "Lcom/moneyfarm/tools/Flavor;", "([Lcom/moneyfarm/tools/Flavor;)Z", "notIsFlavor", "developerOptionsEnabled", "customWizardEnabled", "activity", "Landroid/app/Activity;", "customWizardIPAddress", "", "customWizardPort", "customWizard", "tools_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class DevelopmentToolsKt {
    public static final boolean developerOptionsEnabled() {
        return isFlavor(Flavor.QaDev, Flavor.QaStaging);
    }

    public static final boolean customWizardEnabled(Activity activity) {
        return activity != null && PreferenceManager.getDefaultSharedPreferences(activity).getBoolean(DevelopmentConstantsKt.SH_PREF_CUSTOM_WIZARD, false);
    }

    public static final String customWizardIPAddress(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return PreferenceManager.getDefaultSharedPreferences(activity).getString(DevelopmentConstantsKt.SH_PREF_CUSTOM_WIZARD_IP_ADDRESS, "");
    }

    public static final String customWizardPort(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return PreferenceManager.getDefaultSharedPreferences(activity).getString(DevelopmentConstantsKt.SH_PREF_CUSTOM_WIZARD_PORT, "");
    }

    public static final String customWizard(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return IConstantsKt.HTTP_SCHEMA + customWizardIPAddress(activity) + ":" + customWizardPort(activity);
    }

    public static final boolean isFlavor(Flavor... flavors) {
        Intrinsics.checkNotNullParameter(flavors, "flavors");
        ArrayList arrayList = new ArrayList(flavors.length);
        for (Flavor flavor : flavors) {
            arrayList.add(flavor.getKey());
        }
        return arrayList.contains("playStore");
    }

    public static final boolean notIsFlavor(Flavor... flavors) {
        Intrinsics.checkNotNullParameter(flavors, "flavors");
        ArrayList arrayList = new ArrayList(flavors.length);
        for (Flavor flavor : flavors) {
            arrayList.add(flavor.getKey());
        }
        return !arrayList.contains("playStore");
    }
}
