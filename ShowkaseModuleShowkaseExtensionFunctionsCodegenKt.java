package com.moneyfarm;

import android.content.Context;
import android.content.Intent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.android.showkase.models.Showkase;
import com.airbnb.android.showkase.models.ShowkaseElementsMetadata;
import com.airbnb.android.showkase.models.ShowkaseProvider;
import com.airbnb.android.showkase.ui.ShowkaseBrowserActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShowkaseModuleShowkaseExtensionFunctionsCodegen.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0002¨\u0006\u0007"}, d2 = {"getBrowserIntent", "Landroid/content/Intent;", "Lcom/airbnb/android/showkase/models/Showkase;", "context", "Landroid/content/Context;", "getMetadata", "Lcom/airbnb/android/showkase/models/ShowkaseElementsMetadata;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes7.dex */
public final class ShowkaseModuleShowkaseExtensionFunctionsCodegenKt {
    public static final Intent getBrowserIntent(Showkase showkase, Context context) {
        Intrinsics.checkNotNullParameter(showkase, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) ShowkaseBrowserActivity.class);
        intent.putExtra("SHOWKASE_ROOT_MODULE", "com.moneyfarm.ShowkaseModule");
        return intent;
    }

    public static final ShowkaseElementsMetadata getMetadata(Showkase showkase) {
        Intrinsics.checkNotNullParameter(showkase, "<this>");
        try {
            Object newInstance = Class.forName("com.moneyfarm.ShowkaseModuleCodegen").getDeclaredConstructor(null).newInstance(null);
            Intrinsics.checkNotNull(newInstance, "null cannot be cast to non-null type com.airbnb.android.showkase.models.ShowkaseProvider");
            return ((ShowkaseProvider) newInstance).metadata();
        } catch (ClassNotFoundException unused) {
            throw new IllegalStateException("The class wasn't generated correctly. Make sure that you have setup Showkase correctly by following the steps here - https://github.com/airbnb/Showkase#Installation.".toString());
        }
    }
}
