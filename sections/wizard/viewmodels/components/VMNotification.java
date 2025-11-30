package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.WizardNotification;
import com.moneyfarm.sections.wizard.WizardManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VMNotification.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0016\u001a\u00020\rH\u0002J\u0006\u0010\u0017\u001a\u00020\u0013J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMNotification;", "", "notification", "Lcom/moneyfarm/data/legacy/WizardNotification;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Lcom/moneyfarm/data/legacy/WizardNotification;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "getNotification", "()Lcom/moneyfarm/data/legacy/WizardNotification;", "getManager", "()Lcom/moneyfarm/sections/wizard/WizardManager;", "title", "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "canBeClosed", "", "getCanBeClosed", "()Z", "getKey", "hidden", "setHidden", "", "value", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMNotification {
    private final WizardManager manager;
    private final WizardNotification notification;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public VMNotification(WizardNotification notification, WizardManager manager) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.notification = notification;
        this.manager = manager;
    }

    public final WizardManager getManager() {
        return this.manager;
    }

    public final WizardNotification getNotification() {
        return this.notification;
    }

    /* compiled from: VMNotification.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMNotification$Companion;", "", "<init>", "()V", "wrap", "", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMNotification;", "notifications", "Lcom/moneyfarm/data/legacy/WizardNotification;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<VMNotification> wrap(List<WizardNotification> notifications, WizardManager manager) {
            List filterNotNull;
            Intrinsics.checkNotNullParameter(manager, "manager");
            ArrayList arrayList = new ArrayList();
            if (notifications != null && (filterNotNull = CollectionsKt.filterNotNull(notifications)) != null) {
                List list = filterNotNull;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Boolean.valueOf(arrayList.add(new VMNotification((WizardNotification) it.next(), manager))));
                }
            }
            return arrayList;
        }
    }

    public final String getTitle() {
        return this.notification.getTitle();
    }

    public final String getMessage() {
        return this.notification.getMessage();
    }

    public final boolean getCanBeClosed() {
        return this.notification.getCanBeClosed();
    }

    private final String getKey() {
        return "hiddenNotification." + this.notification.getId();
    }

    public final boolean hidden() {
        Object value = this.manager.getValue(getKey());
        return Intrinsics.areEqual((Object) (value instanceof Boolean ? (Boolean) value : null), (Object) true);
    }

    public final void setHidden(boolean value) {
        this.manager.setValue(getKey(), Boolean.valueOf(value));
    }
}
