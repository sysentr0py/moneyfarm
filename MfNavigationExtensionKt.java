package com.moneyfarm;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.ds.utils.TypefaceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MfNavigationExtension.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a(\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"setupToolbar", "", "Lcom/moneyfarm/MfAbsFragment;", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "title", "", "navigationEnabled", "", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes7.dex */
public final class MfNavigationExtensionKt {
    public static /* synthetic */ void setupToolbar$default(MfAbsFragment mfAbsFragment, Toolbar toolbar, CharSequence charSequence, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        setupToolbar(mfAbsFragment, toolbar, charSequence, z);
    }

    public static final void setupToolbar(MfAbsFragment mfAbsFragment, Toolbar toolbar, CharSequence charSequence, boolean z) {
        Intrinsics.checkNotNullParameter(mfAbsFragment, "<this>");
        if (toolbar == null) {
            return;
        }
        if (!z) {
            toolbar.setNavigationIcon((Drawable) null);
        }
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.MfNavigationExtensionKt$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MfNavigationExtensionKt.setupToolbar$lambda$0(view);
            }
        });
        if (charSequence != null) {
            toolbar.setTitle(charSequence);
        }
        FragmentActivity activity = mfAbsFragment.getActivity();
        if (activity == null || !(activity instanceof MfAbsActivity)) {
            return;
        }
        TypefaceUtils.INSTANCE.setTypeface(mfAbsFragment.getActivity(), com.moneyfarm.designSystem.R.font.font_family_inter_semibold, toolbar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupToolbar$lambda$0(View view) {
        CommonUtils.INSTANCE.closeKeyboard(view);
    }
}
