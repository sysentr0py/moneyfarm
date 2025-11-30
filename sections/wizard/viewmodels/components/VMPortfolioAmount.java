package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.MoneyTextWatcher;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.data.p002enum.PortfolioType;
import com.moneyfarm.domain.entities.PortfolioConstraintCreation;
import com.moneyfarm.domain.entities.PortfolioConstraintThresholdsAmountRange;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import defpackage.getReadableAddress;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: VMPortfolioAmount.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001=B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u0015H\u0016J\u0019\u0010\u001c\u001a\u00020\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u001eJ-\u0010\u001f\u001a\u00020\u00152%\u0010 \u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0011J\u001d\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010$¢\u0006\u0002\u0010%J5\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00030&2\u0006\u0010\"\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010(J\b\u0010)\u001a\u00020\u001aH\u0002J\u000e\u0010*\u001a\u00020+2\u0006\u0010\"\u001a\u00020\u000eJ\u000e\u0010,\u001a\u00020+2\u0006\u0010\"\u001a\u00020\u000eJ\u0006\u0010-\u001a\u00020\u000eJ\u0006\u0010.\u001a\u00020\u000eJ\u0006\u0010/\u001a\u00020\u000eJ\u0006\u00100\u001a\u00020\u000eJ\u0006\u00101\u001a\u00020\u000eJ\r\u00102\u001a\u0004\u0018\u00010$¢\u0006\u0002\u00103J\u000e\u00104\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$J\r\u00105\u001a\u0004\u0018\u00010$¢\u0006\u0002\u00103J\u000e\u00106\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$J\r\u00107\u001a\u0004\u0018\u00010$¢\u0006\u0002\u00103J\u000e\u00108\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$J\r\u00109\u001a\u0004\u0018\u00010$¢\u0006\u0002\u00103J\u000e\u0010:\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$J\r\u0010;\u001a\u0004\u0018\u00010$¢\u0006\u0002\u00103J\u000e\u0010<\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$R\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR-\u0010\u0010\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioAmount;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "mConstraints", "", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;", "[Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;", "mConstraintAlert", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "alertText", "", "mConstraintManager", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation$ConstraintManager;", "initValidator", "Lkotlin/Function0;", "", "onClearStorage", "setConstraints", "constraints", "([Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;)V", "setConstraintAlert", "constraintAlert", "isValid", "constraint", "value", "", "(Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;Ljava/lang/Double;)Z", "Lkotlin/Pair;", "thresholdType", "(Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;Ljava/lang/Double;Ljava/lang/String;)Lkotlin/Pair;", "validateMultipleFieldsConstraints", "getMinAmount", "Ljava/math/BigDecimal;", "getMaxAmount", "getOneTimePersonalConstraint", "getMonthlyPersonalConstraint", "getOneTimeEmployerConstraint", "getMonthlyEmployerConstraint", "getOneTimeTransferConstraint", "getOneTimePersonal", "()Ljava/lang/Double;", "setOneTimePersonal", "getMonthlyPersonal", "setMonthlyPersonal", "getOneTimeEmployer", "setOneTimeEmployer", "getMonthlyEmployer", "setMonthlyEmployer", "getOneTimeTransfer", "setOneTimeTransfer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMPortfolioAmount extends VMComponent {
    private static final String MONTHLY_EMPLOYER_KEY = "monthlyEmployer";
    private static final String MONTHLY_PERSONAL_KEY = "monthlyPersonal";
    private static final String ONE_TIME_EMPLOYER_KEY = "oneTimeEmployer";
    private static final String ONE_TIME_PERSONAL_KEY = "oneTimePersonal";
    private static final String ONE_TIME_TRANSFER_KEY = "oneTimeTransfer";
    private Function1<? super String, Unit> mConstraintAlert;
    private final PortfolioConstraintCreation.ConstraintManager mConstraintManager;
    private PortfolioConstraintCreation[] mConstraints;
    public static final int $stable = 8;

    /* compiled from: VMPortfolioAmount.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PortfolioType.values().length];
            try {
                iArr[PortfolioType.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioType.ISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PortfolioType.JISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PortfolioType.SIPP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPortfolioAmount(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.mConstraints = new PortfolioConstraintCreation[0];
        this.mConstraintManager = new PortfolioConstraintCreation.ConstraintManager() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioAmount$mConstraintManager$1
            @Override // com.moneyfarm.domain.entities.PortfolioConstraintCreation.ConstraintManager
            public BigDecimal getAmount(PortfolioConstraintCreation.Field[] fieldArr) {
                return super.getAmount(fieldArr);
            }

            @Override // com.moneyfarm.domain.entities.PortfolioConstraintCreation.ConstraintManager
            public BigDecimal getOneTimePersonal() {
                Double oneTimePersonal = VMPortfolioAmount.this.getOneTimePersonal();
                return oneTimePersonal != null ? new BigDecimal(String.valueOf(oneTimePersonal.doubleValue())) : BigDecimal.ZERO;
            }

            @Override // com.moneyfarm.domain.entities.PortfolioConstraintCreation.ConstraintManager
            public BigDecimal getMonthlyPersonal() {
                Double monthlyPersonal = VMPortfolioAmount.this.getMonthlyPersonal();
                return monthlyPersonal != null ? new BigDecimal(String.valueOf(monthlyPersonal.doubleValue())) : BigDecimal.ZERO;
            }

            @Override // com.moneyfarm.domain.entities.PortfolioConstraintCreation.ConstraintManager
            public BigDecimal getOneTimeEmployer() {
                Double oneTimeEmployer = VMPortfolioAmount.this.getOneTimeEmployer();
                return oneTimeEmployer != null ? new BigDecimal(String.valueOf(oneTimeEmployer.doubleValue())) : BigDecimal.ZERO;
            }

            @Override // com.moneyfarm.domain.entities.PortfolioConstraintCreation.ConstraintManager
            public BigDecimal getMonthlyEmployer() {
                Double monthlyEmployer = VMPortfolioAmount.this.getMonthlyEmployer();
                return monthlyEmployer != null ? new BigDecimal(String.valueOf(monthlyEmployer.doubleValue())) : BigDecimal.ZERO;
            }

            @Override // com.moneyfarm.domain.entities.PortfolioConstraintCreation.ConstraintManager
            public BigDecimal getOneTimeTransfer() {
                Double oneTimeTransfer = VMPortfolioAmount.this.getOneTimeTransfer();
                return oneTimeTransfer != null ? new BigDecimal(String.valueOf(oneTimeTransfer.doubleValue())) : BigDecimal.ZERO;
            }
        };
        setValidator(initValidator());
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioAmount$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$0;
                initValidator$lambda$0 = VMPortfolioAmount.initValidator$lambda$0(VMPortfolioAmount.this);
                return Boolean.valueOf(initValidator$lambda$0);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$0(VMPortfolioAmount vMPortfolioAmount) {
        Object param = vMPortfolioAmount.getParam("thresholdType");
        PortfolioType portfolioType = null;
        String str = param instanceof String ? (String) param : null;
        Object param2 = vMPortfolioAmount.getParam("portfolioType");
        String str2 = param2 instanceof String ? (String) param2 : null;
        PortfolioType[] values = PortfolioType.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            PortfolioType portfolioType2 = values[i];
            PortfolioType portfolioType3 = portfolioType2;
            if (str2 != null && StringsKt.equals(str2, portfolioType3.getKey(), true)) {
                portfolioType = portfolioType2;
                break;
            }
            i++;
        }
        PortfolioType portfolioType4 = portfolioType;
        int i2 = portfolioType4 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[portfolioType4.ordinal()];
        return (i2 == 1 || i2 == 2 || i2 == 3) ? vMPortfolioAmount.isValid(vMPortfolioAmount.getOneTimePersonalConstraint(), vMPortfolioAmount.getOneTimePersonal(), str).getFirst().booleanValue() && vMPortfolioAmount.isValid(vMPortfolioAmount.getMonthlyPersonalConstraint(), vMPortfolioAmount.getMonthlyPersonal(), str).getFirst().booleanValue() : i2 == 4 && vMPortfolioAmount.isValid(vMPortfolioAmount.getOneTimePersonalConstraint(), vMPortfolioAmount.getOneTimePersonal()) && vMPortfolioAmount.isValid(vMPortfolioAmount.getMonthlyPersonalConstraint(), vMPortfolioAmount.getMonthlyPersonal()) && vMPortfolioAmount.isValid(vMPortfolioAmount.getOneTimeEmployerConstraint(), vMPortfolioAmount.getOneTimeEmployer()) && vMPortfolioAmount.isValid(vMPortfolioAmount.getMonthlyEmployerConstraint(), vMPortfolioAmount.getMonthlyEmployer()) && vMPortfolioAmount.isValid(vMPortfolioAmount.getOneTimeTransferConstraint(), vMPortfolioAmount.getOneTimeTransfer()) && vMPortfolioAmount.validateMultipleFieldsConstraints();
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public void onClearStorage() {
        getManager().setValue(getKey(ONE_TIME_PERSONAL_KEY), null);
        getManager().setValue(getKey(MONTHLY_PERSONAL_KEY), null);
        getManager().setValue(getKey(ONE_TIME_EMPLOYER_KEY), null);
        getManager().setValue(getKey(MONTHLY_EMPLOYER_KEY), null);
        getManager().setValue(getKey(ONE_TIME_TRANSFER_KEY), null);
    }

    public final void setConstraints(PortfolioConstraintCreation[] constraints) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        this.mConstraints = constraints;
    }

    public final void setConstraintAlert(Function1<? super String, Unit> constraintAlert) {
        this.mConstraintAlert = constraintAlert;
    }

    public final boolean isValid(PortfolioConstraintCreation constraint, Double value) {
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        if (value == null) {
            return true;
        }
        value.doubleValue();
        if (value.doubleValue() <= 0.0d) {
            if (constraint.getZeroAllowed()) {
                return MoneyTextWatcher.INSTANCE.isValid(value.doubleValue(), 0.0d, getMaxAmount(constraint).doubleValue());
            }
            return MoneyTextWatcher.INSTANCE.isValid(value.doubleValue(), 1.0E-6d, getMaxAmount(constraint).doubleValue());
        }
        return MoneyTextWatcher.INSTANCE.isValid(value.doubleValue(), getMinAmount(constraint).doubleValue(), getMaxAmount(constraint).doubleValue());
    }

    public final Pair<Boolean, String> isValid(PortfolioConstraintCreation constraint, Double value, String thresholdType) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Object obj;
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        boolean z = true;
        if (value != null) {
            value.doubleValue();
            PortfolioConstraintThresholdsAmountRange[] thresholds = constraint.getThresholds();
            if (thresholds != null) {
                ArrayList arrayList3 = new ArrayList();
                for (PortfolioConstraintThresholdsAmountRange portfolioConstraintThresholdsAmountRange : thresholds) {
                    if (Intrinsics.areEqual(thresholdType, portfolioConstraintThresholdsAmountRange.getType())) {
                        arrayList3.add(portfolioConstraintThresholdsAmountRange);
                    }
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            String str = thresholdType;
            if (str == null || str.length() == 0 || (arrayList2 = arrayList) == null || arrayList2.isEmpty()) {
                return TuplesKt.to(Boolean.valueOf(isValid(constraint, value)), null);
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                PortfolioConstraintThresholdsAmountRange portfolioConstraintThresholdsAmountRange2 = (PortfolioConstraintThresholdsAmountRange) obj;
                if (!MoneyTextWatcher.INSTANCE.isValid(value.doubleValue(), portfolioConstraintThresholdsAmountRange2.getRange().getMin().doubleValue(), portfolioConstraintThresholdsAmountRange2.getRange().getMax().doubleValue())) {
                    break;
                }
            }
            PortfolioConstraintThresholdsAmountRange portfolioConstraintThresholdsAmountRange3 = (PortfolioConstraintThresholdsAmountRange) obj;
            String type = portfolioConstraintThresholdsAmountRange3 != null ? portfolioConstraintThresholdsAmountRange3.getType() : null;
            String str2 = type;
            if (str2 != null && str2.length() != 0) {
                z = false;
            }
            return TuplesKt.to(Boolean.valueOf(z), type);
        }
        return TuplesKt.to(true, null);
    }

    private final boolean validateMultipleFieldsConstraints() {
        PortfolioConstraintCreation.Reason reason;
        String label$default;
        PortfolioConstraintCreation.Reason reason2;
        PortfolioConstraintCreation.Reason reason3;
        PortfolioConstraintCreation[] portfolioConstraintCreationArr = this.mConstraints;
        ArrayList arrayList = new ArrayList();
        int length = portfolioConstraintCreationArr.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                break;
            }
            PortfolioConstraintCreation portfolioConstraintCreation = portfolioConstraintCreationArr[i];
            PortfolioConstraintCreation.Filter filter = portfolioConstraintCreation.getFilter();
            if ((filter != null ? filter.getRange().contains(this.mConstraintManager.getAmount(filter.getFields())) : true) && portfolioConstraintCreation.checkAmount(this.mConstraintManager.getAmount(portfolioConstraintCreation.getFields()))) {
                z = false;
            }
            if (z) {
                arrayList.add(portfolioConstraintCreation);
            }
            i++;
        }
        PortfolioConstraintCreation portfolioConstraintCreation2 = (PortfolioConstraintCreation) CollectionsKt.firstOrNull((List) arrayList);
        if (portfolioConstraintCreation2 == null) {
            Function1<? super String, Unit> function1 = this.mConstraintAlert;
            if (function1 != null) {
                function1.invoke(null);
            }
            return true;
        }
        BigDecimal amount = this.mConstraintManager.getAmount(portfolioConstraintCreation2.getFields());
        Function1<? super String, Unit> function12 = this.mConstraintAlert;
        if (function12 != null) {
            String str = "";
            if (amount.doubleValue() >= getMinAmount(portfolioConstraintCreation2).doubleValue() ? !(amount.doubleValue() <= getMaxAmount(portfolioConstraintCreation2).doubleValue() ? (reason = portfolioConstraintCreation2.getReason()) == null || (label$default = getReadableAddress.getLabel$default(reason, amount, null, 2, null)) == null : (reason2 = portfolioConstraintCreation2.getReason()) == null || (label$default = getReadableAddress.getLabel$default(reason2, getMaxAmount(portfolioConstraintCreation2), null, 2, null)) == null) : !((reason3 = portfolioConstraintCreation2.getReason()) == null || (label$default = getReadableAddress.getLabel$default(reason3, getMinAmount(portfolioConstraintCreation2), null, 2, null)) == null)) {
                str = label$default;
            }
            function12.invoke(str);
        }
        return false;
    }

    public final BigDecimal getMinAmount(PortfolioConstraintCreation constraint) {
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        return constraint.getRange().getMin();
    }

    public final BigDecimal getMaxAmount(PortfolioConstraintCreation constraint) {
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        return constraint.getRange().getMax();
    }

    public final PortfolioConstraintCreation getOneTimePersonalConstraint() {
        return PortfolioConstraintCreation.INSTANCE.getConstraint(PortfolioConstraintCreation.Field.OneTimePersonal, this.mConstraints, this.mConstraintManager);
    }

    public final PortfolioConstraintCreation getMonthlyPersonalConstraint() {
        return PortfolioConstraintCreation.INSTANCE.getConstraint(PortfolioConstraintCreation.Field.MonthlyPersonal, this.mConstraints, this.mConstraintManager);
    }

    public final PortfolioConstraintCreation getOneTimeEmployerConstraint() {
        return PortfolioConstraintCreation.INSTANCE.getConstraint(PortfolioConstraintCreation.Field.OneTimeEmployer, this.mConstraints, this.mConstraintManager);
    }

    public final PortfolioConstraintCreation getMonthlyEmployerConstraint() {
        return PortfolioConstraintCreation.INSTANCE.getConstraint(PortfolioConstraintCreation.Field.MonthlyEmployer, this.mConstraints, this.mConstraintManager);
    }

    public final PortfolioConstraintCreation getOneTimeTransferConstraint() {
        return PortfolioConstraintCreation.INSTANCE.getConstraint(PortfolioConstraintCreation.Field.OneTimeTransfer, this.mConstraints, this.mConstraintManager);
    }

    public final Double getOneTimePersonal() {
        Object value = getManager().getValue(getKey(ONE_TIME_PERSONAL_KEY));
        if (value instanceof Double) {
            return (Double) value;
        }
        return null;
    }

    public final void setOneTimePersonal(double value) {
        getManager().setValue(getKey(ONE_TIME_PERSONAL_KEY), Double.valueOf(value));
    }

    public final Double getMonthlyPersonal() {
        Object value = getManager().getValue(getKey(MONTHLY_PERSONAL_KEY));
        if (value instanceof Double) {
            return (Double) value;
        }
        return null;
    }

    public final void setMonthlyPersonal(double value) {
        getManager().setValue(getKey(MONTHLY_PERSONAL_KEY), Double.valueOf(value));
    }

    public final Double getOneTimeEmployer() {
        Object value = getManager().getValue(getKey(ONE_TIME_EMPLOYER_KEY));
        if (value instanceof Double) {
            return (Double) value;
        }
        return null;
    }

    public final void setOneTimeEmployer(double value) {
        getManager().setValue(getKey(ONE_TIME_EMPLOYER_KEY), Double.valueOf(value));
    }

    public final Double getMonthlyEmployer() {
        Object value = getManager().getValue(getKey(MONTHLY_EMPLOYER_KEY));
        if (value instanceof Double) {
            return (Double) value;
        }
        return null;
    }

    public final void setMonthlyEmployer(double value) {
        getManager().setValue(getKey(MONTHLY_EMPLOYER_KEY), Double.valueOf(value));
    }

    public final Double getOneTimeTransfer() {
        Object value = getManager().getValue(getKey(ONE_TIME_TRANSFER_KEY));
        if (value instanceof Double) {
            return (Double) value;
        }
        return null;
    }

    public final void setOneTimeTransfer(double value) {
        getManager().setValue(getKey(ONE_TIME_TRANSFER_KEY), Double.valueOf(value));
    }
}
