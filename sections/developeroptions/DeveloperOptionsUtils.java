package com.moneyfarm.sections.developeroptions;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.model.KeyPath;
import com.moneyfarm.R;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeveloperOptionsUtils.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsUtils;", "", "<init>", "()V", "showMfaAuthorizationRequest", "", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DeveloperOptionsUtils {
    public static final int $stable = 0;
    public static final DeveloperOptionsUtils INSTANCE = new DeveloperOptionsUtils();

    private DeveloperOptionsUtils() {
    }

    public final void showMfaAuthorizationRequest(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Context requireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        BottomSheetContent style = new BottomSheetContent(requireContext).setAnimatedIcon(R.raw.ic_animated_bell, Integer.valueOf(com.moneyfarm.designSystem.R.color.InterfaceFeedbackInfoLightest), new LottieAnimationParam(new KeyPath("**"), com.moneyfarm.designSystem.R.color.InterfaceFeedbackInfoStrong)).setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14350getMfaAuthorizationRequestTitleJxLJQgU(), new MfSParam[0])).setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14349getMfaAuthorizationRequestSubtitleJxLJQgU(), new MfSParam(MfSParam.Key.Location.INSTANCE, "Developer options"))).setStyle(BottomSheetContent.Style.Result);
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(fragment), style, null, 2, null);
        BottomSheetContent.setButton$default(style, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14348getMfaAuthorizationRequestCtaDenyJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsUtils$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
        BottomSheetContent.setButton$default(style, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14347getMfaAuthorizationRequestCtaAllowJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.DeveloperOptionsUtils$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }
}
