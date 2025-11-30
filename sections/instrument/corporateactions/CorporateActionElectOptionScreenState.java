package com.moneyfarm.sections.instrument.corporateactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.Set;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionElectOptionScreenState.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001#B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J9\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionScreenState;", "", "optionUIModel", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;", "inputFieldValue", "", "inputQuantity", "Ljava/math/BigDecimal;", "validationErrors", "", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionScreenState$ValidationError;", "<init>", "(Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/util/Set;)V", "getOptionUIModel", "()Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;", "getInputFieldValue", "()Ljava/lang/String;", "getInputQuantity", "()Ljava/math/BigDecimal;", "getValidationErrors", "()Ljava/util/Set;", "submissionEnabled", "", "getSubmissionEnabled", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "ValidationError", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class CorporateActionElectOptionScreenState {
    public static final int $stable = 0;
    private final String inputFieldValue;
    private final BigDecimal inputQuantity;
    private final CorporateActionElectOptionUIModel optionUIModel;
    private final Set<ValidationError> validationErrors;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CorporateActionElectOptionScreenState copy$default(CorporateActionElectOptionScreenState corporateActionElectOptionScreenState, CorporateActionElectOptionUIModel corporateActionElectOptionUIModel, String str, BigDecimal bigDecimal, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            corporateActionElectOptionUIModel = corporateActionElectOptionScreenState.optionUIModel;
        }
        if ((i & 2) != 0) {
            str = corporateActionElectOptionScreenState.inputFieldValue;
        }
        if ((i & 4) != 0) {
            bigDecimal = corporateActionElectOptionScreenState.inputQuantity;
        }
        if ((i & 8) != 0) {
            set = corporateActionElectOptionScreenState.validationErrors;
        }
        return corporateActionElectOptionScreenState.copy(corporateActionElectOptionUIModel, str, bigDecimal, set);
    }

    /* renamed from: component1, reason: from getter */
    public final CorporateActionElectOptionUIModel getOptionUIModel() {
        return this.optionUIModel;
    }

    /* renamed from: component2, reason: from getter */
    public final String getInputFieldValue() {
        return this.inputFieldValue;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getInputQuantity() {
        return this.inputQuantity;
    }

    public final Set<ValidationError> component4() {
        return this.validationErrors;
    }

    public final CorporateActionElectOptionScreenState copy(CorporateActionElectOptionUIModel optionUIModel, String inputFieldValue, BigDecimal inputQuantity, Set<? extends ValidationError> validationErrors) {
        Intrinsics.checkNotNullParameter(optionUIModel, "optionUIModel");
        Intrinsics.checkNotNullParameter(inputFieldValue, "inputFieldValue");
        Intrinsics.checkNotNullParameter(validationErrors, "validationErrors");
        return new CorporateActionElectOptionScreenState(optionUIModel, inputFieldValue, inputQuantity, validationErrors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorporateActionElectOptionScreenState)) {
            return false;
        }
        CorporateActionElectOptionScreenState corporateActionElectOptionScreenState = (CorporateActionElectOptionScreenState) other;
        return Intrinsics.areEqual(this.optionUIModel, corporateActionElectOptionScreenState.optionUIModel) && Intrinsics.areEqual(this.inputFieldValue, corporateActionElectOptionScreenState.inputFieldValue) && Intrinsics.areEqual(this.inputQuantity, corporateActionElectOptionScreenState.inputQuantity) && Intrinsics.areEqual(this.validationErrors, corporateActionElectOptionScreenState.validationErrors);
    }

    public int hashCode() {
        int hashCode = ((this.optionUIModel.hashCode() * 31) + this.inputFieldValue.hashCode()) * 31;
        BigDecimal bigDecimal = this.inputQuantity;
        return ((hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31) + this.validationErrors.hashCode();
    }

    public String toString() {
        return "CorporateActionElectOptionScreenState(optionUIModel=" + this.optionUIModel + ", inputFieldValue=" + this.inputFieldValue + ", inputQuantity=" + this.inputQuantity + ", validationErrors=" + this.validationErrors + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CorporateActionElectOptionScreenState(CorporateActionElectOptionUIModel optionUIModel, String inputFieldValue, BigDecimal bigDecimal, Set<? extends ValidationError> validationErrors) {
        Intrinsics.checkNotNullParameter(optionUIModel, "optionUIModel");
        Intrinsics.checkNotNullParameter(inputFieldValue, "inputFieldValue");
        Intrinsics.checkNotNullParameter(validationErrors, "validationErrors");
        this.optionUIModel = optionUIModel;
        this.inputFieldValue = inputFieldValue;
        this.inputQuantity = bigDecimal;
        this.validationErrors = validationErrors;
    }

    public final CorporateActionElectOptionUIModel getOptionUIModel() {
        return this.optionUIModel;
    }

    public final String getInputFieldValue() {
        return this.inputFieldValue;
    }

    public final BigDecimal getInputQuantity() {
        return this.inputQuantity;
    }

    public final Set<ValidationError> getValidationErrors() {
        return this.validationErrors;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CorporateActionElectOptionScreenState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionScreenState$ValidationError;", "", "<init>", "(Ljava/lang/String;I)V", "AboveAvailableCash", "AboveMaxQuantity", "BelowMinQuantity", "NotMultipleOfStepSize", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ValidationError {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ValidationError[] $VALUES;
        public static final ValidationError AboveAvailableCash = new ValidationError("AboveAvailableCash", 0);
        public static final ValidationError AboveMaxQuantity = new ValidationError("AboveMaxQuantity", 1);
        public static final ValidationError BelowMinQuantity = new ValidationError("BelowMinQuantity", 2);
        public static final ValidationError NotMultipleOfStepSize = new ValidationError("NotMultipleOfStepSize", 3);

        private static final /* synthetic */ ValidationError[] $values() {
            return new ValidationError[]{AboveAvailableCash, AboveMaxQuantity, BelowMinQuantity, NotMultipleOfStepSize};
        }

        public static EnumEntries<ValidationError> getEntries() {
            return $ENTRIES;
        }

        public static ValidationError valueOf(String str) {
            return (ValidationError) Enum.valueOf(ValidationError.class, str);
        }

        public static ValidationError[] values() {
            return (ValidationError[]) $VALUES.clone();
        }

        private ValidationError(String str, int i) {
        }

        static {
            ValidationError[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final boolean getSubmissionEnabled() {
        BigDecimal bigDecimal = this.inputQuantity;
        return bigDecimal != null && bigDecimal.compareTo(BigDecimal.ZERO) > 0 && this.validationErrors.isEmpty();
    }
}
