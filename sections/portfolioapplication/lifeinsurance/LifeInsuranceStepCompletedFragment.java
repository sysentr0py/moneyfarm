package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.airbnb.lottie.model.KeyPath;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenLifeInsuranceContactUsSectionBinding;
import com.moneyfarm.databinding.ScreenLifeInsuranceStepCompletedBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LizardPageHeader;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceStepCompletedFragment.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\"\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010'J\u001a\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020!2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0010\u0010+\u001a\u00020)2\u0006\u0010*\u001a\u00020!H&R\u0014\u0010\u0005\u001a\u00020\u0006X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX¤\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\nX¤\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0012\u0010\u000f\u001a\u00020\nX¤\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u0012X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001c8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\fR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsuranceStepCompletedFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "<init>", "()V", "illustration", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LizardPageHeader$Illustration;", "getIllustration", "()Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LizardPageHeader$Illustration;", "titleKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getTitleKey-JxLJQgU", "()Ljava/lang/String;", "markdownKey", "getMarkdownKey-JxLJQgU", "ctaKey", "getCtaKey-JxLJQgU", "showContactUs", "", "getShowContactUs", "()Z", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "viewModel", "", "getViewModel", "()Ljava/lang/Void;", "toolbarTitle", "", "getToolbarTitle", "binding", "Lcom/moneyfarm/databinding/ScreenLifeInsuranceStepCompletedBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onCtaClick", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class LifeInsuranceStepCompletedFragment extends AbsLifeInsuranceStepFragment<AbsLifeInsuranceStepViewModel> {
    public static final int $stable = 8;
    private ScreenLifeInsuranceStepCompletedBinding binding;
    private final LizardPageHeader.Illustration illustration = new LizardPageHeader.Illustration.Animation(R.raw.ic_animated_confirmation, 200, new LottieAnimationParam[]{new LottieAnimationParam(new KeyPath("Symbol", "Shape 1", "Stroke 1"), R.color.InterfaceFeedbackPositiveStrong), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Fill 1"), R.color.InterfaceFeedbackPositiveLightest), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Stroke 1"), R.color.InterfaceFeedbackPositiveLightest)});
    private final boolean showContactUs = true;
    private final Void viewModel;

    /* renamed from: getCtaKey-JxLJQgU */
    protected abstract String mo20509getCtaKeyJxLJQgU();

    /* renamed from: getMarkdownKey-JxLJQgU */
    protected abstract String mo20510getMarkdownKeyJxLJQgU();

    /* renamed from: getTitleKey-JxLJQgU */
    protected abstract String mo20511getTitleKeyJxLJQgU();

    public abstract void onCtaClick(View view);

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    public /* bridge */ /* synthetic */ AbsLifeInsuranceStepViewModel getViewModel() {
        return (AbsLifeInsuranceStepViewModel) this.viewModel;
    }

    protected LizardPageHeader.Illustration getIllustration() {
        return this.illustration;
    }

    protected boolean getShowContactUs() {
        return this.showContactUs;
    }

    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    protected final Void getViewModel() {
        return this.viewModel;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    protected String getToolbarTitle() {
        return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14154getLifeInsuranceBreadcrumbsQuestionnaireTitleJxLJQgU(), new MfSParam[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenLifeInsuranceStepCompletedBinding inflate = ScreenLifeInsuranceStepCompletedBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        NestedScrollView root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ScreenLifeInsuranceStepCompletedBinding screenLifeInsuranceStepCompletedBinding = this.binding;
        if (screenLifeInsuranceStepCompletedBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceStepCompletedBinding = null;
        }
        LizardPageHeader.setup$default(screenLifeInsuranceStepCompletedBinding.header, getIllustration(), isNotAttached.m4toTextrcJrKQc(mo20511getTitleKeyJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(mo20510getMarkdownKeyJxLJQgU(), new MfSParam[0]), null, 8, null);
        ScreenLifeInsuranceStepCompletedBinding screenLifeInsuranceStepCompletedBinding2 = this.binding;
        if (screenLifeInsuranceStepCompletedBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceStepCompletedBinding2 = null;
        }
        ScreenLifeInsuranceContactUsSectionBinding screenLifeInsuranceContactUsSectionBinding = screenLifeInsuranceStepCompletedBinding2.contactUs;
        LinearLayout root = screenLifeInsuranceContactUsSectionBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(getShowContactUs() ? 0 : 8);
        if (getShowContactUs()) {
            Intrinsics.checkNotNull(screenLifeInsuranceContactUsSectionBinding);
            setup(screenLifeInsuranceContactUsSectionBinding);
        }
        ScreenLifeInsuranceStepCompletedBinding screenLifeInsuranceStepCompletedBinding3 = this.binding;
        if (screenLifeInsuranceStepCompletedBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceStepCompletedBinding3 = null;
        }
        ButtonSimple buttonSimple = screenLifeInsuranceStepCompletedBinding3.cta;
        ButtonSimple.setText$default(buttonSimple, isNotAttached.m4toTextrcJrKQc(mo20509getCtaKeyJxLJQgU(), new MfSParam[0]), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceStepCompletedFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LifeInsuranceStepCompletedFragment.this.onCtaClick(view2);
            }
        });
    }
}
