package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VMMultiSelect.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\u0014\u0010\u0015\u001a\u00020\u00102\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0017J\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003J\u001a\u0010\u0019\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00130\u001a\u0018\u00010\u0012¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMMultiSelect;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "initValidator", "Lkotlin/Function0;", "", "onClearStorage", "", "getPreselectedValue", "", "", "getValue", "setValue", "value", "", "getCaption", "getAnswers", "", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMMultiSelect extends VMComponent {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMMultiSelect(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        setValidator(initValidator());
    }

    /* compiled from: VMMultiSelect.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0004\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMMultiSelect$Companion;", "", "<init>", "()V", "checkIncompatibilities", "", "answers", "", "", "", "selectedAnswerIDs", "incompatibilities", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void checkIncompatibilities(List<? extends Map<String, ? extends Object>> answers, List<? extends Object> selectedAnswerIDs, Set<Object> incompatibilities) {
            Intrinsics.checkNotNullParameter(answers, "answers");
            Intrinsics.checkNotNullParameter(selectedAnswerIDs, "selectedAnswerIDs");
            Intrinsics.checkNotNullParameter(incompatibilities, "incompatibilities");
            incompatibilities.clear();
            ArrayList arrayList = new ArrayList();
            for (Object obj : answers) {
                if (CollectionsKt.contains(selectedAnswerIDs, ((Map) obj).get("id"))) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object obj2 = ((Map) it.next()).get("incompatibility");
                List list = obj2 instanceof List ? (List) obj2 : null;
                if (list == null) {
                    list = CollectionsKt.emptyList();
                }
                CollectionsKt.addAll(arrayList2, list);
            }
            incompatibilities.addAll(arrayList2);
        }
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMMultiSelect$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$1;
                initValidator$lambda$1 = VMMultiSelect.initValidator$lambda$1(VMMultiSelect.this);
                return Boolean.valueOf(initValidator$lambda$1);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$1(VMMultiSelect vMMultiSelect) {
        List list;
        if (!vMMultiSelect.getValue().isEmpty() || vMMultiSelect.getComponent().isMandatory()) {
            if (vMMultiSelect.getValue().isEmpty()) {
                return false;
            }
            Iterator<T> it = vMMultiSelect.getValue().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Object param = vMMultiSelect.getParam("invalidAnswers");
                list = param instanceof List ? (List) param : null;
                if (list != null && list.contains(next)) {
                    list = next;
                    break;
                }
            }
            if (list != null) {
                return false;
            }
        }
        return true;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public void onClearStorage() {
        getManager().setValue(getKey("answers"), null);
        getManager().setValue(getKey("answersString"), null);
    }

    public final List<Object> getPreselectedValue() {
        Object param = getParam("selectedAnswers");
        List<Object> list = param instanceof List ? (List) param : null;
        if (list != null) {
            setValue(CollectionsKt.toMutableList((Collection) list));
            return list;
        }
        return CollectionsKt.emptyList();
    }

    public final List<Object> getValue() {
        Object value = getManager().getValue(getKey("answers"));
        List<Object> list = value instanceof List ? (List) value : null;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final void setValue(List<Object> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getManager().setValue(getKey("answers"), value.isEmpty() ? null : CollectionsKt.toList(value));
        getManager().setValue(getKey("answersString"), value.isEmpty() ? null : CollectionsKt.joinToString$default(value, ",", null, null, 0, null, null, 62, null));
    }

    public final String getCaption() {
        Object param = getParam("caption");
        if (param instanceof String) {
            return (String) param;
        }
        return null;
    }

    public final List<Map<String, Object>> getAnswers() {
        Object param = getParam("answers");
        if (param instanceof List) {
            return (List) param;
        }
        return null;
    }
}
