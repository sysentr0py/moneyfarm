package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentSimpleContainerClosableBinding;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.components.VMNotification;
import com.moneyfarm.ui.CellNotification;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationComponent.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/NotificationComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerClosableBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerClosableBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mCell", "Lcom/moneyfarm/ui/CellNotification;", "setupComponent", "", "notification", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMNotification;", "onClose", "Lkotlin/Function0;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class NotificationComponent extends AbsComponent {
    public static final int $stable = 8;
    private final UiComponentSimpleContainerClosableBinding binding;
    private final CellNotification mCell;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ NotificationComponent(ViewGroup viewGroup, UiComponentSimpleContainerClosableBinding uiComponentSimpleContainerClosableBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, uiComponentSimpleContainerClosableBinding, multiComponentPageDelegate);
        if ((i & 2) != 0) {
            uiComponentSimpleContainerClosableBinding = UiComponentSimpleContainerClosableBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(uiComponentSimpleContainerClosableBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public NotificationComponent(ViewGroup viewGroup, UiComponentSimpleContainerClosableBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r2, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        RelativeLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CellNotification cellNotification = new CellNotification(context);
        this.mCell = cellNotification;
        this.itemView.setId(R.id.wizard_notification_component);
        cellNotification.setStyle(NotificationType.Info.INSTANCE);
        binding.contentWrapper.addView(cellNotification);
    }

    public final void setupComponent(final VMNotification notification, final Function0<Unit> onClose) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        if (notification.hidden()) {
            this.itemView.setVisibility(8);
            return;
        }
        this.binding.contentWrapper.setPadding(this.itemView.getPaddingLeft(), this.itemView.getResources().getDimensionPixelSize(adapterPosition() == 0 ? R.dimen.CommonMargin12 : R.dimen.CommonMargin4), this.itemView.getPaddingRight(), this.itemView.getPaddingBottom());
        this.binding.close.setVisibility(notification.getCanBeClosed() ? 0 : 4);
        this.binding.close.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.NotificationComponent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotificationComponent.setupComponent$lambda$0(VMNotification.this, onClose, view);
            }
        });
        this.mCell.setTitle(MfS.INSTANCE.smithers(notification.getTitle(), new MfSParam[0]));
        this.mCell.setText(MfS.INSTANCE.smithers(notification.getMessage(), new MfSParam[0]));
        this.itemView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$0(VMNotification vMNotification, Function0 function0, View view) {
        vMNotification.setHidden(true);
        function0.invoke();
    }
}
