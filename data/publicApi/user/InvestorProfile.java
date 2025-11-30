package com.moneyfarm.data.publicApi.user;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: InvestorProfile.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0004;<=>BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eB]\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0012J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003JS\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0007HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001J%\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0001¢\u0006\u0002\b:R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u001cR\u001e\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010!R\u001c\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010\u0016R\u001c\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0014\u001a\u0004\b%\u0010\u0016¨\u0006?"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/InvestorProfile;", "", "questionnaireAnswersId", "", "name", "Lcom/moneyfarm/data/publicApi/user/InvestorProfile$Name;", "level", "", "maxLevel", "status", "Lcom/moneyfarm/data/publicApi/user/InvestorProfile$Status;", "updatedAt", "expirationDate", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/user/InvestorProfile$Name;IILcom/moneyfarm/data/publicApi/user/InvestorProfile$Status;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/moneyfarm/data/publicApi/user/InvestorProfile$Name;IILcom/moneyfarm/data/publicApi/user/InvestorProfile$Status;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getQuestionnaireAnswersId$annotations", "()V", "getQuestionnaireAnswersId", "()Ljava/lang/String;", "getName$annotations", "getName", "()Lcom/moneyfarm/data/publicApi/user/InvestorProfile$Name;", "getLevel$annotations", "getLevel", "()I", "getMaxLevel$annotations", "getMaxLevel", "getStatus$annotations", "getStatus", "()Lcom/moneyfarm/data/publicApi/user/InvestorProfile$Status;", "getUpdatedAt$annotations", "getUpdatedAt", "getExpirationDate$annotations", "getExpirationDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Name", "Status", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class InvestorProfile {

    @SerializedName("expirationDate")
    private final String expirationDate;

    @SerializedName("level")
    private final int level;

    @SerializedName("maxLevel")
    private final int maxLevel;

    @SerializedName("name")
    private final Name name;

    @SerializedName("questionnaireAnswersId")
    private final String questionnaireAnswersId;

    @SerializedName("status")
    private final Status status;

    @SerializedName("updatedAt")
    private final String updatedAt;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.user.InvestorProfile$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = InvestorProfile._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.user.InvestorProfile$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = InvestorProfile._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.user.InvestorProfile.Name", Name.values(), new String[]{"conservative", "focussed", "driven", "exploring", "adventurous", "pioneering"}, new Annotation[][]{null, null, null, null, null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.user.InvestorProfile.Status", Status.values(), new String[]{"valid", "expired"}, new Annotation[][]{null, null}, null);
    }

    public static /* synthetic */ InvestorProfile copy$default(InvestorProfile investorProfile, String str, Name name, int i, int i2, Status status, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = investorProfile.questionnaireAnswersId;
        }
        if ((i3 & 2) != 0) {
            name = investorProfile.name;
        }
        if ((i3 & 4) != 0) {
            i = investorProfile.level;
        }
        if ((i3 & 8) != 0) {
            i2 = investorProfile.maxLevel;
        }
        if ((i3 & 16) != 0) {
            status = investorProfile.status;
        }
        if ((i3 & 32) != 0) {
            str2 = investorProfile.updatedAt;
        }
        if ((i3 & 64) != 0) {
            str3 = investorProfile.expirationDate;
        }
        String str4 = str2;
        String str5 = str3;
        Status status2 = status;
        int i4 = i;
        return investorProfile.copy(str, name, i4, i2, status2, str4, str5);
    }

    @SerialName("expirationDate")
    public static /* synthetic */ void getExpirationDate$annotations() {
    }

    @SerialName("level")
    public static /* synthetic */ void getLevel$annotations() {
    }

    @SerialName("maxLevel")
    public static /* synthetic */ void getMaxLevel$annotations() {
    }

    @SerialName("name")
    public static /* synthetic */ void getName$annotations() {
    }

    @SerialName("questionnaireAnswersId")
    public static /* synthetic */ void getQuestionnaireAnswersId$annotations() {
    }

    @SerialName("status")
    public static /* synthetic */ void getStatus$annotations() {
    }

    @SerialName("updatedAt")
    public static /* synthetic */ void getUpdatedAt$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getQuestionnaireAnswersId() {
        return this.questionnaireAnswersId;
    }

    /* renamed from: component2, reason: from getter */
    public final Name getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final int getLevel() {
        return this.level;
    }

    /* renamed from: component4, reason: from getter */
    public final int getMaxLevel() {
        return this.maxLevel;
    }

    /* renamed from: component5, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* renamed from: component6, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    /* renamed from: component7, reason: from getter */
    public final String getExpirationDate() {
        return this.expirationDate;
    }

    public final InvestorProfile copy(String questionnaireAnswersId, Name name, int level, int maxLevel, Status status, String updatedAt, String expirationDate) {
        Intrinsics.checkNotNullParameter(questionnaireAnswersId, "questionnaireAnswersId");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        Intrinsics.checkNotNullParameter(expirationDate, "expirationDate");
        return new InvestorProfile(questionnaireAnswersId, name, level, maxLevel, status, updatedAt, expirationDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvestorProfile)) {
            return false;
        }
        InvestorProfile investorProfile = (InvestorProfile) other;
        return Intrinsics.areEqual(this.questionnaireAnswersId, investorProfile.questionnaireAnswersId) && this.name == investorProfile.name && this.level == investorProfile.level && this.maxLevel == investorProfile.maxLevel && this.status == investorProfile.status && Intrinsics.areEqual(this.updatedAt, investorProfile.updatedAt) && Intrinsics.areEqual(this.expirationDate, investorProfile.expirationDate);
    }

    public int hashCode() {
        int hashCode = this.questionnaireAnswersId.hashCode() * 31;
        Name name = this.name;
        int hashCode2 = (((((hashCode + (name == null ? 0 : name.hashCode())) * 31) + Integer.hashCode(this.level)) * 31) + Integer.hashCode(this.maxLevel)) * 31;
        Status status = this.status;
        return ((((hashCode2 + (status != null ? status.hashCode() : 0)) * 31) + this.updatedAt.hashCode()) * 31) + this.expirationDate.hashCode();
    }

    public String toString() {
        return "InvestorProfile(questionnaireAnswersId=" + this.questionnaireAnswersId + ", name=" + this.name + ", level=" + this.level + ", maxLevel=" + this.maxLevel + ", status=" + this.status + ", updatedAt=" + this.updatedAt + ", expirationDate=" + this.expirationDate + ")";
    }

    /* compiled from: InvestorProfile.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/InvestorProfile$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/user/InvestorProfile;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<InvestorProfile> serializer() {
            return InvestorProfile$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InvestorProfile(int i, String str, Name name, int i2, int i3, Status status, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (127 != (i & 127)) {
            PluginExceptionsKt.throwMissingFieldException(i, 127, InvestorProfile$$serializer.INSTANCE.getDescriptor());
        }
        this.questionnaireAnswersId = str;
        this.name = name;
        this.level = i2;
        this.maxLevel = i3;
        this.status = status;
        this.updatedAt = str2;
        this.expirationDate = str3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(InvestorProfile self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.questionnaireAnswersId);
        output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.name);
        output.encodeIntElement(serialDesc, 2, self.level);
        output.encodeIntElement(serialDesc, 3, self.maxLevel);
        output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.status);
        output.encodeStringElement(serialDesc, 5, self.updatedAt);
        output.encodeStringElement(serialDesc, 6, self.expirationDate);
    }

    public InvestorProfile(String questionnaireAnswersId, Name name, int i, int i2, Status status, String updatedAt, String expirationDate) {
        Intrinsics.checkNotNullParameter(questionnaireAnswersId, "questionnaireAnswersId");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        Intrinsics.checkNotNullParameter(expirationDate, "expirationDate");
        this.questionnaireAnswersId = questionnaireAnswersId;
        this.name = name;
        this.level = i;
        this.maxLevel = i2;
        this.status = status;
        this.updatedAt = updatedAt;
        this.expirationDate = expirationDate;
    }

    public final String getQuestionnaireAnswersId() {
        return this.questionnaireAnswersId;
    }

    public final Name getName() {
        return this.name;
    }

    public final int getLevel() {
        return this.level;
    }

    public final int getMaxLevel() {
        return this.maxLevel;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final String getExpirationDate() {
        return this.expirationDate;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: InvestorProfile.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/InvestorProfile$Name;", "", "<init>", "(Ljava/lang/String;I)V", "Conservative", "Focussed", "Driven", "Exploring", "Adventurous", "Pioneering", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Name {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Name[] $VALUES;

        @SerializedName("conservative")
        @SerialName("conservative")
        public static final Name Conservative = new Name("Conservative", 0);

        @SerializedName("focussed")
        @SerialName("focussed")
        public static final Name Focussed = new Name("Focussed", 1);

        @SerializedName("driven")
        @SerialName("driven")
        public static final Name Driven = new Name("Driven", 2);

        @SerializedName("exploring")
        @SerialName("exploring")
        public static final Name Exploring = new Name("Exploring", 3);

        @SerializedName("adventurous")
        @SerialName("adventurous")
        public static final Name Adventurous = new Name("Adventurous", 4);

        @SerializedName("pioneering")
        @SerialName("pioneering")
        public static final Name Pioneering = new Name("Pioneering", 5);

        private static final /* synthetic */ Name[] $values() {
            return new Name[]{Conservative, Focussed, Driven, Exploring, Adventurous, Pioneering};
        }

        public static EnumEntries<Name> getEntries() {
            return $ENTRIES;
        }

        public static Name valueOf(String str) {
            return (Name) Enum.valueOf(Name.class, str);
        }

        public static Name[] values() {
            return (Name[]) $VALUES.clone();
        }

        private Name(String str, int i) {
        }

        static {
            Name[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: InvestorProfile.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/InvestorProfile$Status;", "", "<init>", "(Ljava/lang/String;I)V", "Valid", "Expired", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;

        @SerializedName("valid")
        @SerialName("valid")
        public static final Status Valid = new Status("Valid", 0);

        @SerializedName("expired")
        @SerialName("expired")
        public static final Status Expired = new Status("Expired", 1);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Valid, Expired};
        }

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        private Status(String str, int i) {
        }

        static {
            Status[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
