package com.moneyfarm.sections.mfa.fragments.abs;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.model.KeyPath;
import com.moneyfarm.databinding.ScreenMfaInfoBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderIconMarkdown;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsInfoFragment.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u001a\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010#\u001a\u00020$H\u0014J\u0010\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0012\u0010\u0014\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0017\u0010\u0012¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/abs/AbsInfoFragment;", "Lcom/moneyfarm/sections/mfa/fragments/AbsMFAFragment;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/ScreenMfaInfoBinding;", "infoImage", "", "getInfoImage", "()I", "infoTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getInfoTitle-JxLJQgU", "()Ljava/lang/String;", "infoTitleParams", "", "Lcom/moneyfarm/i18n/MfSParam;", "getInfoTitleParams", "()[Lcom/moneyfarm/i18n/MfSParam;", "[Lcom/moneyfarm/i18n/MfSParam;", "infoCaption", "getInfoCaption-JxLJQgU", "infoCaptionParams", "getInfoCaptionParams", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "isContinueEnabled", "", "setupIcon", "resId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsInfoFragment extends AbsMFAFragment {
    public static final int $stable = 8;
    private ScreenMfaInfoBinding binding;
    private final MfSParam[] infoTitleParams = new MfSParam[0];
    private final MfSParam[] infoCaptionParams = new MfSParam[0];

    /* renamed from: getInfoCaption-JxLJQgU, reason: not valid java name */
    public abstract String getInfoCaption();

    public abstract int getInfoImage();

    /* renamed from: getInfoTitle-JxLJQgU, reason: not valid java name */
    public abstract String getInfoTitle();

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    protected boolean isContinueEnabled() {
        return true;
    }

    public MfSParam[] getInfoTitleParams() {
        return this.infoTitleParams;
    }

    public MfSParam[] getInfoCaptionParams() {
        return this.infoCaptionParams;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenMfaInfoBinding inflate = ScreenMfaInfoBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        LinearLayout root = inflate.getRoot();
        root.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        Intrinsics.checkNotNullExpressionValue(root, "apply(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ScreenMfaInfoBinding screenMfaInfoBinding = this.binding;
        if (screenMfaInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenMfaInfoBinding = null;
        }
        HeaderIconMarkdown headerIconMarkdown = screenMfaInfoBinding.mfaInfoHeader;
        setupIcon(getInfoImage());
        MfS.Companion companion = MfS.INSTANCE;
        String infoTitle = getInfoTitle();
        MfSParam[] infoTitleParams = getInfoTitleParams();
        headerIconMarkdown.setTitle(companion.m12700smithersCeaDx_A(infoTitle, (MfSParam[]) Arrays.copyOf(infoTitleParams, infoTitleParams.length)), 1);
        MfS.Companion companion2 = MfS.INSTANCE;
        String infoCaption = getInfoCaption();
        MfSParam[] infoCaptionParams = getInfoCaptionParams();
        headerIconMarkdown.setMarkdown(companion2.m12700smithersCeaDx_A(infoCaption, (MfSParam[]) Arrays.copyOf(infoCaptionParams, infoCaptionParams.length)), 1, Integer.valueOf(R.color.TextParagraphLight));
        ScreenMfaInfoBinding screenMfaInfoBinding2 = this.binding;
        if (screenMfaInfoBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenMfaInfoBinding2 = null;
        }
        ButtonSimple buttonSimple = screenMfaInfoBinding2.mfaInfoCtaSecondary;
        Intrinsics.checkNotNull(buttonSimple);
        ButtonSimple buttonSimple2 = buttonSimple;
        buttonSimple2.setVisibility(!MfSSmithersKey.m12706equalsimpl0(getCtaSecondaryLabel(), MfSSmithersKey.INSTANCE.m17584getUndefinedJxLJQgU()) ? 0 : 8);
        if (buttonSimple2.getVisibility() == 0) {
            ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(getCtaSecondaryLabel(), new MfSParam[0]), false, 2, null);
            buttonSimple.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
            buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsInfoFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AbsInfoFragment.onViewCreated$lambda$3$lambda$2(AbsInfoFragment.this, view2);
                }
            });
        }
        checkContinue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3$lambda$2(AbsInfoFragment absInfoFragment, View view) {
        absInfoFragment.getCtaSecondaryCallback().invoke();
    }

    private final void setupIcon(int resId) {
        ScreenMfaInfoBinding screenMfaInfoBinding = this.binding;
        if (screenMfaInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenMfaInfoBinding = null;
        }
        HeaderIconMarkdown headerIconMarkdown = screenMfaInfoBinding.mfaInfoHeader;
        if (getInfoImage() == R.raw.ic_animated_confirmation) {
            headerIconMarkdown.setAnimation(getInfoImage(), false, 1, 200L, new LottieAnimationParam(new KeyPath("Symbol", "Shape 1", "Stroke 1"), R.color.InterfaceFeedbackPositiveStrong), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Fill 1"), R.color.InterfaceFeedbackPositiveLightest), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Stroke 1"), R.color.InterfaceFeedbackPositiveLightest));
        } else {
            headerIconMarkdown.setIcon(getInfoImage(), 1);
        }
    }
}
