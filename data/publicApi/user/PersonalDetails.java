package com.moneyfarm.data.publicApi.user;

import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import io.sentry.protocol.Geo;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: PersonalDetails.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0004<=>?BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eBa\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010%Jb\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u00020\f2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0010HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001J%\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0001¢\u0006\u0002\b;R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u0017R\u001e\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0015\u001a\u0004\b\"\u0010#R \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010&\u0012\u0004\b$\u0010\u0015\u001a\u0004\b\u000b\u0010%¨\u0006@"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/PersonalDetails;", "", "firstName", "", "middleName", "lastName", HintConstants.AUTOFILL_HINT_GENDER, "Lcom/moneyfarm/data/publicApi/user/PersonalDetails$Gender;", "dateOfBirth", "birthPlace", "Lcom/moneyfarm/data/publicApi/user/PersonalDetails$BirthPlace;", "isUsPerson", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/user/PersonalDetails$Gender;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/user/PersonalDetails$BirthPlace;Ljava/lang/Boolean;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/user/PersonalDetails$Gender;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/user/PersonalDetails$BirthPlace;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFirstName$annotations", "()V", "getFirstName", "()Ljava/lang/String;", "getMiddleName$annotations", "getMiddleName", "getLastName$annotations", "getLastName", "getGender$annotations", "getGender", "()Lcom/moneyfarm/data/publicApi/user/PersonalDetails$Gender;", "getDateOfBirth$annotations", "getDateOfBirth", "getBirthPlace$annotations", "getBirthPlace", "()Lcom/moneyfarm/data/publicApi/user/PersonalDetails$BirthPlace;", "isUsPerson$annotations", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/user/PersonalDetails$Gender;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/user/PersonalDetails$BirthPlace;Ljava/lang/Boolean;)Lcom/moneyfarm/data/publicApi/user/PersonalDetails;", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Gender", "BirthPlace", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class PersonalDetails {

    @SerializedName("birthPlace")
    private final BirthPlace birthPlace;

    @SerializedName("dateOfBirth")
    private final String dateOfBirth;

    @SerializedName("firstName")
    private final String firstName;

    @SerializedName(HintConstants.AUTOFILL_HINT_GENDER)
    private final Gender gender;

    @SerializedName("isUsPerson")
    private final Boolean isUsPerson;

    @SerializedName("lastName")
    private final String lastName;

    @SerializedName("middleName")
    private final String middleName;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.user.PersonalDetails$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = PersonalDetails._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.user.PersonalDetails.Gender", Gender.values(), new String[]{"male", "female"}, new Annotation[][]{null, null}, null);
    }

    public static /* synthetic */ PersonalDetails copy$default(PersonalDetails personalDetails, String str, String str2, String str3, Gender gender, String str4, BirthPlace birthPlace, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = personalDetails.firstName;
        }
        if ((i & 2) != 0) {
            str2 = personalDetails.middleName;
        }
        if ((i & 4) != 0) {
            str3 = personalDetails.lastName;
        }
        if ((i & 8) != 0) {
            gender = personalDetails.gender;
        }
        if ((i & 16) != 0) {
            str4 = personalDetails.dateOfBirth;
        }
        if ((i & 32) != 0) {
            birthPlace = personalDetails.birthPlace;
        }
        if ((i & 64) != 0) {
            bool = personalDetails.isUsPerson;
        }
        BirthPlace birthPlace2 = birthPlace;
        Boolean bool2 = bool;
        String str5 = str4;
        String str6 = str3;
        return personalDetails.copy(str, str2, str6, gender, str5, birthPlace2, bool2);
    }

    @SerialName("birthPlace")
    public static /* synthetic */ void getBirthPlace$annotations() {
    }

    @SerialName("dateOfBirth")
    public static /* synthetic */ void getDateOfBirth$annotations() {
    }

    @SerialName("firstName")
    public static /* synthetic */ void getFirstName$annotations() {
    }

    @SerialName(HintConstants.AUTOFILL_HINT_GENDER)
    public static /* synthetic */ void getGender$annotations() {
    }

    @SerialName("lastName")
    public static /* synthetic */ void getLastName$annotations() {
    }

    @SerialName("middleName")
    public static /* synthetic */ void getMiddleName$annotations() {
    }

    @SerialName("isUsPerson")
    public static /* synthetic */ void isUsPerson$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMiddleName() {
        return this.middleName;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* renamed from: component4, reason: from getter */
    public final Gender getGender() {
        return this.gender;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    /* renamed from: component6, reason: from getter */
    public final BirthPlace getBirthPlace() {
        return this.birthPlace;
    }

    /* renamed from: component7, reason: from getter */
    public final Boolean getIsUsPerson() {
        return this.isUsPerson;
    }

    public final PersonalDetails copy(String firstName, String middleName, String lastName, Gender gender, String dateOfBirth, BirthPlace birthPlace, Boolean isUsPerson) {
        return new PersonalDetails(firstName, middleName, lastName, gender, dateOfBirth, birthPlace, isUsPerson);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalDetails)) {
            return false;
        }
        PersonalDetails personalDetails = (PersonalDetails) other;
        return Intrinsics.areEqual(this.firstName, personalDetails.firstName) && Intrinsics.areEqual(this.middleName, personalDetails.middleName) && Intrinsics.areEqual(this.lastName, personalDetails.lastName) && this.gender == personalDetails.gender && Intrinsics.areEqual(this.dateOfBirth, personalDetails.dateOfBirth) && Intrinsics.areEqual(this.birthPlace, personalDetails.birthPlace) && Intrinsics.areEqual(this.isUsPerson, personalDetails.isUsPerson);
    }

    public int hashCode() {
        String str = this.firstName;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.middleName;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastName;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Gender gender = this.gender;
        int hashCode4 = (hashCode3 + (gender == null ? 0 : gender.hashCode())) * 31;
        String str4 = this.dateOfBirth;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        BirthPlace birthPlace = this.birthPlace;
        int hashCode6 = (hashCode5 + (birthPlace == null ? 0 : birthPlace.hashCode())) * 31;
        Boolean bool = this.isUsPerson;
        return hashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "PersonalDetails(firstName=" + this.firstName + ", middleName=" + this.middleName + ", lastName=" + this.lastName + ", gender=" + this.gender + ", dateOfBirth=" + this.dateOfBirth + ", birthPlace=" + this.birthPlace + ", isUsPerson=" + this.isUsPerson + ")";
    }

    /* compiled from: PersonalDetails.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/PersonalDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/user/PersonalDetails;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PersonalDetails> serializer() {
            return PersonalDetails$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PersonalDetails(int i, String str, String str2, String str3, Gender gender, String str4, BirthPlace birthPlace, Boolean bool, SerializationConstructorMarker serializationConstructorMarker) {
        if (127 != (i & 127)) {
            PluginExceptionsKt.throwMissingFieldException(i, 127, PersonalDetails$$serializer.INSTANCE.getDescriptor());
        }
        this.firstName = str;
        this.middleName = str2;
        this.lastName = str3;
        this.gender = gender;
        this.dateOfBirth = str4;
        this.birthPlace = birthPlace;
        this.isUsPerson = bool;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(PersonalDetails self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.firstName);
        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.middleName);
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.lastName);
        output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.gender);
        output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.dateOfBirth);
        output.encodeNullableSerializableElement(serialDesc, 5, PersonalDetails$BirthPlace$$serializer.INSTANCE, self.birthPlace);
        output.encodeNullableSerializableElement(serialDesc, 6, BooleanSerializer.INSTANCE, self.isUsPerson);
    }

    public PersonalDetails(String str, String str2, String str3, Gender gender, String str4, BirthPlace birthPlace, Boolean bool) {
        this.firstName = str;
        this.middleName = str2;
        this.lastName = str3;
        this.gender = gender;
        this.dateOfBirth = str4;
        this.birthPlace = birthPlace;
        this.isUsPerson = bool;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getMiddleName() {
        return this.middleName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final Gender getGender() {
        return this.gender;
    }

    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public final BirthPlace getBirthPlace() {
        return this.birthPlace;
    }

    public final Boolean isUsPerson() {
        return this.isUsPerson;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PersonalDetails.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/PersonalDetails$Gender;", "", "<init>", "(Ljava/lang/String;I)V", "Male", "Female", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Gender {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Gender[] $VALUES;

        @SerializedName("male")
        @SerialName("male")
        public static final Gender Male = new Gender("Male", 0);

        @SerializedName("female")
        @SerialName("female")
        public static final Gender Female = new Gender("Female", 1);

        private static final /* synthetic */ Gender[] $values() {
            return new Gender[]{Male, Female};
        }

        public static EnumEntries<Gender> getEntries() {
            return $ENTRIES;
        }

        public static Gender valueOf(String str) {
            return (Gender) Enum.valueOf(Gender.class, str);
        }

        public static Gender[] values() {
            return (Gender[]) $VALUES.clone();
        }

        private Gender(String str, int i) {
        }

        static {
            Gender[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: PersonalDetails.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002&'B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J)\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\tHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010¨\u0006("}, d2 = {"Lcom/moneyfarm/data/publicApi/user/PersonalDetails$BirthPlace;", "", MediaCallbackResultReceiver.KEY_COUNTRY, "", "geographicRegion", Geo.JsonKeys.CITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCountry$annotations", "()V", "getCountry", "()Ljava/lang/String;", "getGeographicRegion$annotations", "getGeographicRegion", "getCity$annotations", "getCity", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class BirthPlace {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName(Geo.JsonKeys.CITY)
        private final String city;

        @SerializedName(MediaCallbackResultReceiver.KEY_COUNTRY)
        private final String country;

        @SerializedName("geographicRegion")
        private final String geographicRegion;

        public static /* synthetic */ BirthPlace copy$default(BirthPlace birthPlace, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = birthPlace.country;
            }
            if ((i & 2) != 0) {
                str2 = birthPlace.geographicRegion;
            }
            if ((i & 4) != 0) {
                str3 = birthPlace.city;
            }
            return birthPlace.copy(str, str2, str3);
        }

        @SerialName(Geo.JsonKeys.CITY)
        public static /* synthetic */ void getCity$annotations() {
        }

        @SerialName(MediaCallbackResultReceiver.KEY_COUNTRY)
        public static /* synthetic */ void getCountry$annotations() {
        }

        @SerialName("geographicRegion")
        public static /* synthetic */ void getGeographicRegion$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        /* renamed from: component2, reason: from getter */
        public final String getGeographicRegion() {
            return this.geographicRegion;
        }

        /* renamed from: component3, reason: from getter */
        public final String getCity() {
            return this.city;
        }

        public final BirthPlace copy(String country, String geographicRegion, String city) {
            Intrinsics.checkNotNullParameter(country, "country");
            Intrinsics.checkNotNullParameter(city, "city");
            return new BirthPlace(country, geographicRegion, city);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BirthPlace)) {
                return false;
            }
            BirthPlace birthPlace = (BirthPlace) other;
            return Intrinsics.areEqual(this.country, birthPlace.country) && Intrinsics.areEqual(this.geographicRegion, birthPlace.geographicRegion) && Intrinsics.areEqual(this.city, birthPlace.city);
        }

        public int hashCode() {
            int hashCode = this.country.hashCode() * 31;
            String str = this.geographicRegion;
            return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.city.hashCode();
        }

        public String toString() {
            return "BirthPlace(country=" + this.country + ", geographicRegion=" + this.geographicRegion + ", city=" + this.city + ")";
        }

        /* compiled from: PersonalDetails.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/PersonalDetails$BirthPlace$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/user/PersonalDetails$BirthPlace;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<BirthPlace> serializer() {
                return PersonalDetails$BirthPlace$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ BirthPlace(int i, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, PersonalDetails$BirthPlace$$serializer.INSTANCE.getDescriptor());
            }
            this.country = str;
            this.geographicRegion = str2;
            this.city = str3;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(BirthPlace self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.country);
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.geographicRegion);
            output.encodeStringElement(serialDesc, 2, self.city);
        }

        public BirthPlace(String country, String str, String city) {
            Intrinsics.checkNotNullParameter(country, "country");
            Intrinsics.checkNotNullParameter(city, "city");
            this.country = country;
            this.geographicRegion = str;
            this.city = city;
        }

        public final String getCountry() {
            return this.country;
        }

        public final String getGeographicRegion() {
            return this.geographicRegion;
        }

        public final String getCity() {
            return this.city;
        }
    }
}
