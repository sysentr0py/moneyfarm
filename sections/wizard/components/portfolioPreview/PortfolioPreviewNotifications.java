package com.moneyfarm.sections.wizard.components.portfolioPreview;

import android.content.Context;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.WizardNotification;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview;
import io.sentry.Session;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPreviewNotifications.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewNotifications;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/AbsPortfolioPreviewCollapsableSection;", "<init>", "()V", "upRiskNotification", "Lcom/moneyfarm/ds/components/NotificationView;", "covipNotification", Session.JsonKeys.INIT, "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview;", "notificationArea", "Landroid/view/ViewGroup;", "select", "portfolioPreviewState", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioPreviewNotifications extends AbsPortfolioPreviewCollapsableSection {
    public static final int $stable = 8;
    private NotificationView covipNotification;
    private NotificationView upRiskNotification;

    public final void init(VMPortfolioPreview component, ViewGroup notificationArea) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(notificationArea, "notificationArea");
        notificationArea.removeAllViews();
        List<WizardNotification> wizardNotifications = component.getWizardNotifications();
        if (wizardNotifications != null) {
            for (WizardNotification wizardNotification : wizardNotifications) {
                Context context = notificationArea.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                NotificationView notificationView = new NotificationView(context, null, 0, 6, null);
                notificationView.setTitle(MfS.INSTANCE.smithers(wizardNotification.getTitle(), new MfSParam[0]));
                notificationView.setText(MfS.INSTANCE.smithers(wizardNotification.getMessage(), new MfSParam[0]));
                NotificationView.setStyle$default(notificationView, NotificationType.Info.INSTANCE, false, false, 6, null);
                notificationArea.addView(notificationView);
            }
        }
        Context context2 = notificationArea.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        NotificationView notificationView2 = new NotificationView(context2, null, 0, 6, null);
        notificationView2.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17782getWizardComponentPortfolioPreviewAlertUpRiskTitleJxLJQgU(), new MfSParam[0]));
        notificationView2.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17781getWizardComponentPortfolioPreviewAlertUpRiskDescriptionJxLJQgU(), new MfSParam[0]));
        NotificationView.setStyle$default(notificationView2, NotificationType.Warning.INSTANCE, false, false, 6, null);
        notificationView2.setVisibility(8);
        this.upRiskNotification = notificationView2;
        Context context3 = notificationArea.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        NotificationView notificationView3 = new NotificationView(context3, null, 0, 6, null);
        notificationView3.setVisibility(8);
        this.covipNotification = notificationView3;
        NotificationView notificationView4 = this.upRiskNotification;
        NotificationView notificationView5 = null;
        if (notificationView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upRiskNotification");
            notificationView4 = null;
        }
        notificationArea.addView(notificationView4);
        NotificationView notificationView6 = this.covipNotification;
        if (notificationView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("covipNotification");
        } else {
            notificationView5 = notificationView6;
        }
        notificationArea.addView(notificationView5);
    }

    public final void select(VMPortfolioPreview component, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState) {
        NotificationView notificationView;
        boolean z;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(portfolioPreviewState, "portfolioPreviewState");
        NotificationView notificationView2 = this.upRiskNotification;
        if (notificationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upRiskNotification");
            notificationView2 = null;
        }
        notificationView2.setVisibility(component.isSuitabilityUpRisk() ? 0 : 8);
        NotificationView notificationView3 = this.covipNotification;
        if (notificationView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("covipNotification");
            notificationView = null;
        } else {
            notificationView = notificationView3;
        }
        NotificationView notificationView4 = notificationView;
        VMPortfolioPreview.PortfolioPreviewState.CovipAlert covipAlert = portfolioPreviewState.getCovipAlert();
        if (covipAlert != null) {
            notificationView.setText(covipAlert.getLabel());
            NotificationView.setStyle$default(notificationView, covipAlert.getStyle(), false, false, 6, null);
            z = true;
        } else {
            z = false;
        }
        notificationView4.setVisibility(z ? 0 : 8);
    }
}
