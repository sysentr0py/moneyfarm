package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.MoneyTextWatcher;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.domain.entities.BookACallContext;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: VMNumeric.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\"B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\r\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u0012J\u0006\u0010\u001d\u001a\u00020\u0012J\r\u0010\u001e\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120 J\u000e\u0010!\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0012¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMNumeric;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "initValidator", "Lkotlin/Function0;", "", "onClearStorage", "", "getValue", "", "()Ljava/lang/Double;", "setValue", "value", "(Ljava/lang/Double;)V", "getType", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMNumeric$Type;", "getSubtitle", "getDecimalDigits", "", "getMinValue", "getMaxValue", "getDefaultValue", "getSuggestions", "", "trackSuggestion", "Type", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMNumeric extends VMComponent {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMNumeric(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        setValidator(initValidator());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: VMNumeric.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMNumeric$Type;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Currency", "Generic", "Percentage", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Type implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type Currency = new Type("Currency", 0, "currency");
        public static final Type Generic = new Type("Generic", 1, BookACallContext.KEY_GENERIC);
        public static final Type Percentage = new Type("Percentage", 2, "percentage");
        private final String key;

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{Currency, Generic, Percentage};
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        private Type(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMNumeric$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$0;
                initValidator$lambda$0 = VMNumeric.initValidator$lambda$0(VMNumeric.this);
                return Boolean.valueOf(initValidator$lambda$0);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$0(VMNumeric vMNumeric) {
        double doubleValue;
        double doubleValue2;
        Object param = vMNumeric.getParam("minValue");
        Object param2 = vMNumeric.getParam("maxValue");
        Double value = vMNumeric.getValue();
        Long l = param instanceof Long ? (Long) param : null;
        if (l != null) {
            doubleValue = l.longValue();
        } else {
            Double d = param instanceof Double ? (Double) param : null;
            doubleValue = d != null ? d.doubleValue() : 0.0d;
        }
        double d2 = doubleValue;
        Long l2 = param2 instanceof Long ? (Long) param2 : null;
        if (l2 != null) {
            doubleValue2 = l2.longValue();
        } else {
            Double d3 = param2 instanceof Double ? (Double) param2 : null;
            doubleValue2 = d3 != null ? d3.doubleValue() : Double.MAX_VALUE;
        }
        double d4 = doubleValue2;
        if (value != null || vMNumeric.getComponent().isMandatory()) {
            return value != null && MoneyTextWatcher.INSTANCE.isValid(value.doubleValue(), d2, d4);
        }
        return true;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public void onClearStorage() {
        getManager().setValue(getKey("value"), null);
    }

    public final Double getValue() {
        Object value = getManager().getValue(getKey("value"));
        Number number = value instanceof Number ? (Number) value : null;
        if (number != null) {
            return Double.valueOf(number.doubleValue());
        }
        return null;
    }

    public final void setValue(Double value) {
        WizardManager manager = getManager();
        String key = getKey("value");
        Object obj = value;
        if (getDecimalDigits() == 0) {
            obj = value != null ? Integer.valueOf((int) value.doubleValue()) : null;
        }
        manager.setValue(key, obj);
    }

    public final Type getType() {
        Object param = getParam("type");
        Type type = null;
        String str = param instanceof String ? (String) param : null;
        Type[] values = Type.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Type type2 = values[i];
            Type type3 = type2;
            if (str != null && StringsKt.equals(str, type3.getKey(), true)) {
                type = type2;
                break;
            }
            i++;
        }
        Type type4 = type;
        return type4 == null ? Type.Generic : type4;
    }

    public final String getSubtitle() {
        Object param = getParam("subtitle");
        if (param instanceof String) {
            return (String) param;
        }
        return null;
    }

    public final int getDecimalDigits() {
        Object param = getParam("decimalDigits");
        Long l = param instanceof Long ? (Long) param : null;
        if (l != null) {
            return (int) l.longValue();
        }
        Double d = param instanceof Double ? (Double) param : null;
        if (d != null) {
            return (int) d.doubleValue();
        }
        return 0;
    }

    public final double getMinValue() {
        Object param = getParam("minValue");
        if ((param instanceof Long ? (Long) param : null) != null) {
            return r1.longValue();
        }
        Double d = param instanceof Double ? (Double) param : null;
        if (d != null) {
            return d.doubleValue();
        }
        return 0.0d;
    }

    public final double getMaxValue() {
        Object param = getParam("maxValue");
        if ((param instanceof Long ? (Long) param : null) != null) {
            return r1.longValue();
        }
        Double d = param instanceof Double ? (Double) param : null;
        if (d != null) {
            return d.doubleValue();
        }
        return Double.MAX_VALUE;
    }

    public final Double getDefaultValue() {
        Object param = getParam("defaultValue");
        if ((param instanceof Long ? (Long) param : null) != null) {
            return Double.valueOf(r1.longValue());
        }
        if (param instanceof Double) {
            return (Double) param;
        }
        return null;
    }

    public final List<Double> getSuggestions() {
        Object param = getParam("suggestions");
        List list = param instanceof List ? (List) param : null;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Double valueOf = (obj instanceof Long ? (Long) obj : null) != null ? Double.valueOf(r4.longValue()) : obj instanceof Double ? (Double) obj : null;
            if (valueOf != null) {
                arrayList.add(valueOf);
            }
        }
        return arrayList;
    }

    public final void trackSuggestion(double value) {
        trackComponentEvent("suggestionSelected", MapsKt.mapOf(TuplesKt.to("value", Double.valueOf(value))));
    }
}
