package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Regex;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: VMPipBeneficiaries.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002\"#B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aJ\u0016\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001bJ\u000e\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001bJ\u0006\u0010 \u001a\u00020!R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipBeneficiaries;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;Lcom/moneyfarm/core/Datamanager;)V", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "initValidator", "Lkotlin/Function0;", "", "maxBeneficiaryNum", "", "getMaxBeneficiaryNum", "()I", "onClearStorage", "", "getBeneficiaries", "", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipBeneficiaries$Beneficiary;", "setBeneficiary", "index", "item", "removeBeneficiary", "getPlatform", "Lcom/moneyfarm/data/enum/Platform;", "Companion", "Beneficiary", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMPipBeneficiaries extends VMComponent {
    private final Datamanager datamanager;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public final Datamanager getDatamanager() {
        return this.datamanager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPipBeneficiaries(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager, Datamanager datamanager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        this.datamanager = datamanager;
        setValidator(initValidator());
    }

    /* compiled from: VMPipBeneficiaries.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipBeneficiaries$Companion;", "", "<init>", "()V", "isFiscalCodeValid", "", "code", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isFiscalCodeValid(String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new Regex("^[A-Z]{6}[0-9LMNPQRSTUV]{2}[ABCDEHLMPRST]{1}[0-9LMNPQRSTUV]{2}[A-Z]{1}[0-9LMNPQRSTUV]{3}[A-Z]{1}$").matches(code);
        }
    }

    /* compiled from: VMPipBeneficiaries.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002;<BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bBU\b\u0010\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003JE\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\tHÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001J%\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0001¢\u0006\u0002\b:R$\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R$\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R$\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R$\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001f\u0010\u0011\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R$\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\"\u0010\u0011\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006="}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipBeneficiaries$Beneficiary;", "", "firstName", "", "lastName", "birthDate", "birthTown", "fiscalCode", "percentage", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFirstName$annotations", "()V", "getFirstName", "()Ljava/lang/String;", "setFirstName", "(Ljava/lang/String;)V", "getLastName$annotations", "getLastName", "setLastName", "getBirthDate$annotations", "getBirthDate", "setBirthDate", "getBirthTown$annotations", "getBirthTown", "setBirthTown", "getFiscalCode$annotations", "getFiscalCode", "setFiscalCode", "getPercentage$annotations", "getPercentage", "()I", "setPercentage", "(I)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes11.dex */
    public static final /* data */ class Beneficiary {

        @SerializedName("birthDate")
        private String birthDate;

        @SerializedName("birthTown")
        private String birthTown;

        @SerializedName("firstName")
        private String firstName;

        @SerializedName("fiscalCode")
        private String fiscalCode;

        @SerializedName("lastName")
        private String lastName;

        @SerializedName("percentage")
        private int percentage;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public Beneficiary() {
            this((String) null, (String) null, (String) null, (String) null, (String) null, 0, 63, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ Beneficiary copy$default(Beneficiary beneficiary, String str, String str2, String str3, String str4, String str5, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = beneficiary.firstName;
            }
            if ((i2 & 2) != 0) {
                str2 = beneficiary.lastName;
            }
            if ((i2 & 4) != 0) {
                str3 = beneficiary.birthDate;
            }
            if ((i2 & 8) != 0) {
                str4 = beneficiary.birthTown;
            }
            if ((i2 & 16) != 0) {
                str5 = beneficiary.fiscalCode;
            }
            if ((i2 & 32) != 0) {
                i = beneficiary.percentage;
            }
            String str6 = str5;
            int i3 = i;
            return beneficiary.copy(str, str2, str3, str4, str6, i3);
        }

        @SerialName("birthDate")
        public static /* synthetic */ void getBirthDate$annotations() {
        }

        @SerialName("birthTown")
        public static /* synthetic */ void getBirthTown$annotations() {
        }

        @SerialName("firstName")
        public static /* synthetic */ void getFirstName$annotations() {
        }

        @SerialName("fiscalCode")
        public static /* synthetic */ void getFiscalCode$annotations() {
        }

        @SerialName("lastName")
        public static /* synthetic */ void getLastName$annotations() {
        }

        @SerialName("percentage")
        public static /* synthetic */ void getPercentage$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getFirstName() {
            return this.firstName;
        }

        /* renamed from: component2, reason: from getter */
        public final String getLastName() {
            return this.lastName;
        }

        /* renamed from: component3, reason: from getter */
        public final String getBirthDate() {
            return this.birthDate;
        }

        /* renamed from: component4, reason: from getter */
        public final String getBirthTown() {
            return this.birthTown;
        }

        /* renamed from: component5, reason: from getter */
        public final String getFiscalCode() {
            return this.fiscalCode;
        }

        /* renamed from: component6, reason: from getter */
        public final int getPercentage() {
            return this.percentage;
        }

        public final Beneficiary copy(String firstName, String lastName, String birthDate, String birthTown, String fiscalCode, int percentage) {
            Intrinsics.checkNotNullParameter(firstName, "firstName");
            Intrinsics.checkNotNullParameter(lastName, "lastName");
            Intrinsics.checkNotNullParameter(birthDate, "birthDate");
            Intrinsics.checkNotNullParameter(birthTown, "birthTown");
            Intrinsics.checkNotNullParameter(fiscalCode, "fiscalCode");
            return new Beneficiary(firstName, lastName, birthDate, birthTown, fiscalCode, percentage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Beneficiary)) {
                return false;
            }
            Beneficiary beneficiary = (Beneficiary) other;
            return Intrinsics.areEqual(this.firstName, beneficiary.firstName) && Intrinsics.areEqual(this.lastName, beneficiary.lastName) && Intrinsics.areEqual(this.birthDate, beneficiary.birthDate) && Intrinsics.areEqual(this.birthTown, beneficiary.birthTown) && Intrinsics.areEqual(this.fiscalCode, beneficiary.fiscalCode) && this.percentage == beneficiary.percentage;
        }

        public int hashCode() {
            return (((((((((this.firstName.hashCode() * 31) + this.lastName.hashCode()) * 31) + this.birthDate.hashCode()) * 31) + this.birthTown.hashCode()) * 31) + this.fiscalCode.hashCode()) * 31) + Integer.hashCode(this.percentage);
        }

        public String toString() {
            return "Beneficiary(firstName=" + this.firstName + ", lastName=" + this.lastName + ", birthDate=" + this.birthDate + ", birthTown=" + this.birthTown + ", fiscalCode=" + this.fiscalCode + ", percentage=" + this.percentage + ")";
        }

        /* compiled from: VMPipBeneficiaries.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipBeneficiaries$Beneficiary$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipBeneficiaries$Beneficiary;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Beneficiary> serializer() {
                return VMPipBeneficiaries$Beneficiary$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Beneficiary(int i, String str, String str2, String str3, String str4, String str5, int i2, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.firstName = "";
            } else {
                this.firstName = str;
            }
            if ((i & 2) == 0) {
                this.lastName = "";
            } else {
                this.lastName = str2;
            }
            if ((i & 4) == 0) {
                this.birthDate = "";
            } else {
                this.birthDate = str3;
            }
            if ((i & 8) == 0) {
                this.birthTown = "";
            } else {
                this.birthTown = str4;
            }
            if ((i & 16) == 0) {
                this.fiscalCode = "";
            } else {
                this.fiscalCode = str5;
            }
            if ((i & 32) == 0) {
                this.percentage = -1;
            } else {
                this.percentage = i2;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(Beneficiary self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.firstName, "")) {
                output.encodeStringElement(serialDesc, 0, self.firstName);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.lastName, "")) {
                output.encodeStringElement(serialDesc, 1, self.lastName);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.birthDate, "")) {
                output.encodeStringElement(serialDesc, 2, self.birthDate);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.birthTown, "")) {
                output.encodeStringElement(serialDesc, 3, self.birthTown);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.fiscalCode, "")) {
                output.encodeStringElement(serialDesc, 4, self.fiscalCode);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.percentage == -1) {
                return;
            }
            output.encodeIntElement(serialDesc, 5, self.percentage);
        }

        public Beneficiary(String firstName, String lastName, String birthDate, String birthTown, String fiscalCode, int i) {
            Intrinsics.checkNotNullParameter(firstName, "firstName");
            Intrinsics.checkNotNullParameter(lastName, "lastName");
            Intrinsics.checkNotNullParameter(birthDate, "birthDate");
            Intrinsics.checkNotNullParameter(birthTown, "birthTown");
            Intrinsics.checkNotNullParameter(fiscalCode, "fiscalCode");
            this.firstName = firstName;
            this.lastName = lastName;
            this.birthDate = birthDate;
            this.birthTown = birthTown;
            this.fiscalCode = fiscalCode;
            this.percentage = i;
        }

        public /* synthetic */ Beneficiary(String str, String str2, String str3, String str4, String str5, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? -1 : i);
        }

        public final String getFirstName() {
            return this.firstName;
        }

        public final void setFirstName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.firstName = str;
        }

        public final String getLastName() {
            return this.lastName;
        }

        public final void setLastName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.lastName = str;
        }

        public final String getBirthDate() {
            return this.birthDate;
        }

        public final void setBirthDate(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.birthDate = str;
        }

        public final String getBirthTown() {
            return this.birthTown;
        }

        public final void setBirthTown(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.birthTown = str;
        }

        public final String getFiscalCode() {
            return this.fiscalCode;
        }

        public final void setFiscalCode(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.fiscalCode = str;
        }

        public final int getPercentage() {
            return this.percentage;
        }

        public final void setPercentage(int i) {
            this.percentage = i;
        }
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPipBeneficiaries$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$8;
                initValidator$lambda$8 = VMPipBeneficiaries.initValidator$lambda$8(VMPipBeneficiaries.this);
                return Boolean.valueOf(initValidator$lambda$8);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$8(VMPipBeneficiaries vMPipBeneficiaries) {
        List<Beneficiary> beneficiaries = vMPipBeneficiaries.getBeneficiaries();
        boolean z = beneficiaries instanceof Collection;
        if (!z || !beneficiaries.isEmpty()) {
            Iterator<T> it = beneficiaries.iterator();
            while (it.hasNext()) {
                if (((Beneficiary) it.next()).getFirstName().length() <= 0) {
                    break;
                }
            }
        }
        if (!z || !beneficiaries.isEmpty()) {
            Iterator<T> it2 = beneficiaries.iterator();
            while (it2.hasNext()) {
                if (((Beneficiary) it2.next()).getLastName().length() <= 0) {
                    break;
                }
            }
        }
        if (!z || !beneficiaries.isEmpty()) {
            Iterator<T> it3 = beneficiaries.iterator();
            while (it3.hasNext()) {
                if (((Beneficiary) it3.next()).getBirthDate().length() <= 0) {
                    break;
                }
            }
        }
        if (!z || !beneficiaries.isEmpty()) {
            Iterator<T> it4 = beneficiaries.iterator();
            while (it4.hasNext()) {
                if (((Beneficiary) it4.next()).getBirthTown().length() <= 0) {
                    break;
                }
            }
        }
        if (!z || !beneficiaries.isEmpty()) {
            Iterator<T> it5 = beneficiaries.iterator();
            while (it5.hasNext()) {
                if (!INSTANCE.isFiscalCodeValid(((Beneficiary) it5.next()).getFiscalCode())) {
                    break;
                }
            }
        }
        if (!z || !beneficiaries.isEmpty()) {
            Iterator<T> it6 = beneficiaries.iterator();
            while (it6.hasNext()) {
                int percentage = ((Beneficiary) it6.next()).getPercentage();
                if (1 > percentage || percentage >= 101) {
                    break;
                }
            }
        }
        Iterator<T> it7 = beneficiaries.iterator();
        int i = 0;
        while (it7.hasNext()) {
            i += ((Beneficiary) it7.next()).getPercentage();
        }
        return i == 100;
    }

    public final int getMaxBeneficiaryNum() {
        Object param = getParam("maxBeneficiaryNum");
        Number number = param instanceof Number ? (Number) param : null;
        if (number != null) {
            return number.intValue();
        }
        return 1;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public void onClearStorage() {
        getManager().setValue(getKey("pipBeneficiaries"), new ArrayList());
    }

    public final List<Beneficiary> getBeneficiaries() {
        Object value = getManager().getValue(getKey("pipBeneficiaries"));
        List<Beneficiary> list = TypeIntrinsics.isMutableList(value) ? (List) value : null;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        getManager().setValue(getKey("pipBeneficiaries"), arrayList);
        return arrayList;
    }

    public final void setBeneficiary(int index, Beneficiary item) {
        Intrinsics.checkNotNullParameter(item, "item");
        WizardManager manager = getManager();
        String key = getKey("pipBeneficiaries");
        List<Beneficiary> beneficiaries = getBeneficiaries();
        if (beneficiaries.indexOf(item) >= 0 && beneficiaries.indexOf(item) == index) {
            beneficiaries.remove(index);
        }
        beneficiaries.add(index, item);
        Unit unit = Unit.INSTANCE;
        manager.setValue(key, beneficiaries);
    }

    public final void removeBeneficiary(Beneficiary item) {
        Intrinsics.checkNotNullParameter(item, "item");
        WizardManager manager = getManager();
        String key = getKey("pipBeneficiaries");
        List<Beneficiary> beneficiaries = getBeneficiaries();
        beneficiaries.remove(item);
        Unit unit = Unit.INSTANCE;
        manager.setValue(key, beneficiaries);
    }

    public final Platform getPlatform() {
        return this.datamanager.getPlatform();
    }
}
