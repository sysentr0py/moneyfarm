package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsDesignSystemAlertFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemAlertFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemAlertFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemAlert;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$25$lambda$10$lambda$9(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$25$lambda$14$lambda$13(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$25$lambda$16$lambda$15(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$25$lambda$18$lambda$17(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$25$lambda$2$lambda$1(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$25$lambda$20$lambda$19(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$25$lambda$22$lambda$21(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$25$lambda$24$lambda$23(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$25$lambda$8$lambda$7(View view) {
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        addTitle(parent, "Alert Success");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        NotificationView notificationView = new NotificationView(context, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView, NotificationType.Success.INSTANCE, false, false, 6, null);
        notificationView.setTitle("Title content");
        notificationView.setText("Text content");
        Unit unit = Unit.INSTANCE;
        addContent(parent, notificationView);
        addTitle(parent, "Alert Error");
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        NotificationView notificationView2 = new NotificationView(context2, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView2, NotificationType.Error.INSTANCE, false, false, 6, null);
        notificationView2.setTitle("Title content");
        notificationView2.setText("Text content");
        notificationView2.setCTA("Label", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemAlertFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemAlertFragment.setup$lambda$25$lambda$2$lambda$1(view);
            }
        });
        Unit unit2 = Unit.INSTANCE;
        addContent(parent, notificationView2);
        addTitle(parent, "Alert Warning");
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        NotificationView notificationView3 = new NotificationView(context3, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView3, NotificationType.Warning.INSTANCE, false, false, 6, null);
        notificationView3.setTitle("Title content");
        notificationView3.setText("Text content");
        Unit unit3 = Unit.INSTANCE;
        addContent(parent, notificationView3);
        addTitle(parent, "Alert Info");
        Context context4 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        NotificationView notificationView4 = new NotificationView(context4, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView4, NotificationType.Info.INSTANCE, false, false, 6, null);
        notificationView4.setTitle("Title content");
        notificationView4.setText("Text content");
        Unit unit4 = Unit.INSTANCE;
        addContent(parent, notificationView4);
        addTitle(parent, "Alert Loader");
        Context context5 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        NotificationView notificationView5 = new NotificationView(context5, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView5, NotificationType.Loader.INSTANCE, false, false, 6, null);
        notificationView5.setTitle("Title content");
        notificationView5.setText("Text content");
        Unit unit5 = Unit.INSTANCE;
        addContent(parent, notificationView5);
        addTitle(parent, "Alert Tip");
        Context context6 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        NotificationView notificationView6 = new NotificationView(context6, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView6, NotificationType.Tip.INSTANCE, false, false, 6, null);
        notificationView6.setTitle("Title content");
        notificationView6.setText("Text content");
        Unit unit6 = Unit.INSTANCE;
        addContent(parent, notificationView6);
        addTitle(parent, "Alert no text");
        Context context7 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        NotificationView notificationView7 = new NotificationView(context7, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView7, NotificationType.Info.INSTANCE, false, false, 6, null);
        notificationView7.setTitle("Title content");
        notificationView7.setCTA("Label", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemAlertFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemAlertFragment.setup$lambda$25$lambda$8$lambda$7(view);
            }
        });
        Unit unit7 = Unit.INSTANCE;
        addContent(parent, notificationView7);
        addTitle(parent, "Alert no title");
        Context context8 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
        NotificationView notificationView8 = new NotificationView(context8, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView8, NotificationType.Info.INSTANCE, false, false, 6, null);
        notificationView8.setText("Text content");
        notificationView8.setCTA("Label", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemAlertFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemAlertFragment.setup$lambda$25$lambda$10$lambda$9(view);
            }
        });
        Unit unit8 = Unit.INSTANCE;
        addContent(parent, notificationView8);
        addTitle(parent, "Markdown content with link");
        Context context9 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
        NotificationView notificationView9 = new NotificationView(context9, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView9, NotificationType.Info.INSTANCE, false, false, 6, null);
        notificationView9.setText("Un amico ti ha riservato uno sconto dello 0.1% per sei mesi  \n[Regolamento completo](https://mfm-prod-site-assets.moneyfarm.com/it/2021/02/12104326/MGM-Regolamento.pdf)");
        Unit unit9 = Unit.INSTANCE;
        addContent(parent, notificationView9);
        addTitle(parent, "Markdown content with inline link");
        Context context10 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
        NotificationView notificationView10 = new NotificationView(context10, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView10, NotificationType.Info.INSTANCE, false, false, 6, null);
        notificationView10.setText("Un amico ti ha riservato uno sconto dello 0.1% per sei mesi [Regolamento completo](https://mfm-prod-site-assets.moneyfarm.com/it/2021/02/12104326/MGM-Regolamento.pdf)");
        Unit unit10 = Unit.INSTANCE;
        addContent(parent, notificationView10);
        addTitle(parent, "Alert Success full clickable");
        Context context11 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
        NotificationView notificationView11 = new NotificationView(context11, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView11, NotificationType.Success.INSTANCE, false, false, 6, null);
        notificationView11.setTitle("Title content");
        notificationView11.setText("Text content");
        notificationView11.setFullCardClick(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemAlertFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemAlertFragment.setup$lambda$25$lambda$14$lambda$13(view);
            }
        });
        Unit unit11 = Unit.INSTANCE;
        addContent(parent, notificationView11);
        addTitle(parent, "Alert Error full clickable");
        Context context12 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
        NotificationView notificationView12 = new NotificationView(context12, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView12, NotificationType.Error.INSTANCE, false, false, 6, null);
        notificationView12.setTitle("Title content");
        notificationView12.setText("Text content");
        notificationView12.setFullCardClick(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemAlertFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemAlertFragment.setup$lambda$25$lambda$16$lambda$15(view);
            }
        });
        Unit unit12 = Unit.INSTANCE;
        addContent(parent, notificationView12);
        addTitle(parent, "Alert Warning full clickable");
        Context context13 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context13, "getContext(...)");
        NotificationView notificationView13 = new NotificationView(context13, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView13, NotificationType.Warning.INSTANCE, false, false, 6, null);
        notificationView13.setTitle("Title content");
        notificationView13.setText("Text content");
        notificationView13.setFullCardClick(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemAlertFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemAlertFragment.setup$lambda$25$lambda$18$lambda$17(view);
            }
        });
        Unit unit13 = Unit.INSTANCE;
        addContent(parent, notificationView13);
        addTitle(parent, "Alert Info full clickable");
        Context context14 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context14, "getContext(...)");
        NotificationView notificationView14 = new NotificationView(context14, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView14, NotificationType.Info.INSTANCE, false, false, 6, null);
        notificationView14.setTitle("Title content");
        notificationView14.setText("Text content");
        notificationView14.setFullCardClick(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemAlertFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemAlertFragment.setup$lambda$25$lambda$20$lambda$19(view);
            }
        });
        Unit unit14 = Unit.INSTANCE;
        addContent(parent, notificationView14);
        addTitle(parent, "Alert Loader full clickable");
        Context context15 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context15, "getContext(...)");
        NotificationView notificationView15 = new NotificationView(context15, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView15, NotificationType.Loader.INSTANCE, false, false, 6, null);
        notificationView15.setTitle("Title content");
        notificationView15.setText("Text content");
        notificationView15.setFullCardClick(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemAlertFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemAlertFragment.setup$lambda$25$lambda$22$lambda$21(view);
            }
        });
        Unit unit15 = Unit.INSTANCE;
        addContent(parent, notificationView15);
        addTitle(parent, "Alert Tip full clickable");
        Context context16 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context16, "getContext(...)");
        NotificationView notificationView16 = new NotificationView(context16, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView16, NotificationType.Tip.INSTANCE, false, false, 6, null);
        notificationView16.setTitle("Title content");
        notificationView16.setText("Text content");
        notificationView16.setFullCardClick(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemAlertFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemAlertFragment.setup$lambda$25$lambda$24$lambda$23(view);
            }
        });
        Unit unit16 = Unit.INSTANCE;
        addContent(parent, notificationView16);
    }
}
