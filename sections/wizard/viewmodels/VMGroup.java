package com.moneyfarm.sections.wizard.viewmodels;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.WizardDependency;
import com.moneyfarm.data.legacy.WizardGroup;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import defpackage.isNotAttached;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VMGroup.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0002J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0002J\u0014\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011J\u0014\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011J\u0006\u0010\u0015\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/VMGroup;", "", "group", "Lcom/moneyfarm/data/legacy/WizardGroup;", "<init>", "(Lcom/moneyfarm/data/legacy/WizardGroup;)V", "getGroup", "()Lcom/moneyfarm/data/legacy/WizardGroup;", "components", "", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "getComponents", "()Ljava/util/List;", "isHidden", "", "next", "groups", "", "prev", "hasNext", "hasPrev", "isValidForProgress", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMGroup {
    private final List<VMComponent> components;
    private final WizardGroup group;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public VMGroup(WizardGroup group) {
        Intrinsics.checkNotNullParameter(group, "group");
        this.group = group;
        this.components = new ArrayList();
    }

    public final WizardGroup getGroup() {
        return this.group;
    }

    /* compiled from: VMGroup.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/VMGroup$Companion;", "", "<init>", "()V", "wrap", "", "Lcom/moneyfarm/sections/wizard/viewmodels/VMGroup;", "keyPrefix", "", "wizardInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "groups", "Lcom/moneyfarm/data/legacy/WizardGroup;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<VMGroup> wrap(String keyPrefix, VMComponent.WizardFlowInfo wizardInfo, List<WizardGroup> groups, WizardManager manager) {
            List filterNotNull;
            Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
            Intrinsics.checkNotNullParameter(wizardInfo, "wizardInfo");
            Intrinsics.checkNotNullParameter(manager, "manager");
            ArrayList arrayList = new ArrayList();
            if (groups != null && (filterNotNull = CollectionsKt.filterNotNull(groups)) != null) {
                List<WizardGroup> list = filterNotNull;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (WizardGroup wizardGroup : list) {
                    VMGroup vMGroup = new VMGroup(wizardGroup);
                    vMGroup.getComponents().addAll(VMComponent.INSTANCE.wrap(keyPrefix, wizardInfo, wizardGroup.getComponents(), manager));
                    arrayList2.add(Boolean.valueOf(arrayList.add(vMGroup)));
                }
            }
            return arrayList;
        }
    }

    public final List<VMComponent> getComponents() {
        return this.components;
    }

    public final boolean isHidden() {
        if (this.components.isEmpty()) {
            return false;
        }
        List<VMComponent> list = this.components;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((VMComponent) it.next()).isHidden()) {
                return false;
            }
        }
        return true;
    }

    private final VMGroup next(List<VMGroup> groups) {
        return (VMGroup) isNotAttached.next(groups, new Function1() { // from class: com.moneyfarm.sections.wizard.viewmodels.VMGroup$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean next$lambda$1;
                next$lambda$1 = VMGroup.next$lambda$1(VMGroup.this, (VMGroup) obj);
                return Boolean.valueOf(next$lambda$1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean next$lambda$1(VMGroup vMGroup, VMGroup it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.group.getId(), vMGroup.group.getId());
    }

    private final VMGroup prev(List<VMGroup> groups) {
        return (VMGroup) isNotAttached.prev(groups, new Function1() { // from class: com.moneyfarm.sections.wizard.viewmodels.VMGroup$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean prev$lambda$2;
                prev$lambda$2 = VMGroup.prev$lambda$2(VMGroup.this, (VMGroup) obj);
                return Boolean.valueOf(prev$lambda$2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean prev$lambda$2(VMGroup vMGroup, VMGroup it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.group.getId(), vMGroup.group.getId());
    }

    public final boolean hasNext(List<VMGroup> groups) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        VMGroup next = next(groups);
        return (next == null || next.isHidden()) ? false : true;
    }

    public final boolean hasPrev(List<VMGroup> groups) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        VMGroup prev = prev(groups);
        return (prev == null || prev.isHidden()) ? false : true;
    }

    public final boolean isValidForProgress() {
        if (!this.components.isEmpty()) {
            List<VMComponent> list = this.components;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    List<WizardDependency> dependsOn = ((VMComponent) it.next()).getDependsOn();
                    if ((dependsOn == null || dependsOn.isEmpty()) ? false : true) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
