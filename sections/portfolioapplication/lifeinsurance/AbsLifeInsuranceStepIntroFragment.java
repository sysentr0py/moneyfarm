package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.R;
import com.moneyfarm.databinding.ScreenLifeInsuranceContactUsSectionBinding;
import com.moneyfarm.databinding.ScreenLifeInsuranceStepIntroBinding;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderBreadcrumbIntro;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsLifeInsuranceStepIntroFragment.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u0000 (*\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001(B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u001a\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010'\u001a\u00020%H$R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8eX¤\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0012\u0010\u000e\u001a\u00020\u000fX¤\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u000fX¤\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u0015X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepIntroFragment;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepFragment;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/ScreenLifeInsuranceStepIntroBinding;", "stepIndex", "", "getStepIndex", "()I", "illustrationRes", "getIllustrationRes", "titleKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getTitleKey-JxLJQgU", "()Ljava/lang/String;", "markdownKey", "getMarkdownKey-JxLJQgU", "showContactUs", "", "getShowContactUs", "()Z", "notification", "Lcom/moneyfarm/ds/components/NotificationView;", "getNotification", "()Lcom/moneyfarm/ds/components/NotificationView;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onClickContinue", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsLifeInsuranceStepIntroFragment<T extends AbsLifeInsuranceStepViewModel> extends AbsLifeInsuranceStepFragment<T> {

    @Deprecated
    public static final int STEP_COUNT = 4;
    private ScreenLifeInsuranceStepIntroBinding binding;
    private final boolean showContactUs = true;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    protected abstract int getIllustrationRes();

    /* renamed from: getMarkdownKey-JxLJQgU, reason: not valid java name */
    protected abstract String getMarkdownKey();

    public abstract int getStepIndex();

    /* renamed from: getTitleKey-JxLJQgU, reason: not valid java name */
    protected abstract String getTitleKey();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void onClickContinue();

    protected boolean getShowContactUs() {
        return this.showContactUs;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final NotificationView getNotification() {
        ScreenLifeInsuranceStepIntroBinding screenLifeInsuranceStepIntroBinding = this.binding;
        if (screenLifeInsuranceStepIntroBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceStepIntroBinding = null;
        }
        NotificationView notification = screenLifeInsuranceStepIntroBinding.notification;
        Intrinsics.checkNotNullExpressionValue(notification, "notification");
        return notification;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenLifeInsuranceStepIntroBinding inflate = ScreenLifeInsuranceStepIntroBinding.inflate(inflater, container, false);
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
        ScreenLifeInsuranceStepIntroBinding screenLifeInsuranceStepIntroBinding = this.binding;
        if (screenLifeInsuranceStepIntroBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceStepIntroBinding = null;
        }
        HeaderBreadcrumbIntro headerBreadcrumbIntro = screenLifeInsuranceStepIntroBinding.content;
        headerBreadcrumbIntro.setStepCounter(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m17697getWizardComponentGroupHeaderBreadcrumbCounterJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Count.INSTANCE, getStepIndex() + 1), new MfSParam((MfSParam.Key) MfSParam.Key.Total.INSTANCE, 4)), 1);
        headerBreadcrumbIntro.setIcon(getIllustrationRes(), 1);
        headerBreadcrumbIntro.setIconSize(R.dimen.HeaderIconLargeHeight, R.dimen.HeaderIconLargeHeight);
        headerBreadcrumbIntro.setTitle(isNotAttached.m4toTextrcJrKQc(getTitleKey(), new MfSParam[0]), 1);
        HeaderBaseMarkdown.setMarkdown$default(headerBreadcrumbIntro, isNotAttached.m4toTextrcJrKQc(getMarkdownKey(), new MfSParam[0]), com.moneyfarm.designSystem.R.color.TextLabelLight, null, 4, null);
        ScreenLifeInsuranceStepIntroBinding screenLifeInsuranceStepIntroBinding2 = this.binding;
        if (screenLifeInsuranceStepIntroBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceStepIntroBinding2 = null;
        }
        ScreenLifeInsuranceContactUsSectionBinding screenLifeInsuranceContactUsSectionBinding = screenLifeInsuranceStepIntroBinding2.contactUs;
        LinearLayout root = screenLifeInsuranceContactUsSectionBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(getShowContactUs() ? 0 : 8);
        if (getShowContactUs()) {
            Intrinsics.checkNotNull(screenLifeInsuranceContactUsSectionBinding);
            setup(screenLifeInsuranceContactUsSectionBinding);
            LinearLayout root2 = screenLifeInsuranceContactUsSectionBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            LinearLayout linearLayout = root2;
            linearLayout.setPadding(linearLayout.getPaddingLeft(), 0, linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
        }
        ScreenLifeInsuranceStepIntroBinding screenLifeInsuranceStepIntroBinding3 = this.binding;
        if (screenLifeInsuranceStepIntroBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenLifeInsuranceStepIntroBinding3 = null;
        }
        ButtonSimple buttonSimple = screenLifeInsuranceStepIntroBinding3.cta;
        ButtonSimple.setText$default(buttonSimple, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepIntroFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AbsLifeInsuranceStepIntroFragment.this.onClickContinue();
            }
        });
    }

    /* compiled from: AbsLifeInsuranceStepIntroFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepIntroFragment$Companion;", "", "<init>", "()V", "STEP_COUNT", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
