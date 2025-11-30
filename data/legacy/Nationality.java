package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.google.gson.annotations.SerializedName;
import defpackage.read;
import io.sentry.protocol.ViewHierarchyNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ReferenceArraySerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: Nationality.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 >2\u00020\u0001:\u0004;<=>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BY\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0002\u0010\u0012J\u0010\u0010(\u001a\u00020)2\b\b\u0001\u0010*\u001a\u00020\u0005J\u0006\u0010+\u001a\u00020\u0005J\u0006\u0010/\u001a\u00020\rJ\u000e\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\u000bJ\u001e\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001022\b\b\u0002\u00103\u001a\u00020\rJ%\u00104\u001a\u00020)2\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0001¢\u0006\u0002\b:R0\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006@FX\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R&\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R.\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010!\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b\f\u0010#\"\u0004\b$\u0010%R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010\u0018R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010,\u001a\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b-\u0010\u0003\u001a\u0004\b.\u0010\u0016¨\u0006?"}, d2 = {"Lcom/moneyfarm/data/legacy/Nationality;", "", "<init>", "()V", "seen0", "", "name", "", "iso", "identifiers", "", "Lcom/moneyfarm/data/legacy/Nationality$Identifier;", "isIdentifierRequired", "", "mLabel", "mFlagResId", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;[Lcom/moneyfarm/data/legacy/Nationality$Identifier;ZLjava/lang/String;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "value", "getName$annotations", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getIso$annotations", "getIso", "setIso", "getIdentifiers$annotations", "getIdentifiers", "()[Lcom/moneyfarm/data/legacy/Nationality$Identifier;", "setIdentifiers", "([Lcom/moneyfarm/data/legacy/Nationality$Identifier;)V", "[Lcom/moneyfarm/data/legacy/Nationality$Identifier;", "isIdentifierRequired$annotations", "()Z", "setIdentifierRequired", "(Z)V", "getMLabel", "setMLabel", "setFlagResId", "", "resId", "getFlagResId", "flagResName", "getFlagResName$annotations", "getFlagResName", "isValid", ViewHierarchyNode.JsonKeys.IDENTIFIER, "getPutBody", "", "withIdentifiers", "write$Self", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Identifier", "Response", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final class Nationality {

    @SerializedName("identifiers")
    private Identifier[] identifiers;

    @SerializedName("isIdentifierRequired")
    private boolean isIdentifierRequired;

    @SerializedName(ExifInterface.TAG_RW2_ISO)
    private String iso;
    private int mFlagResId;
    private String mLabel;

    @SerializedName("name")
    private String name;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.Nationality$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = Nationality._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ReferenceArraySerializer(Reflection.getOrCreateKotlinClass(Identifier.class), Nationality$Identifier$$serializer.INSTANCE);
    }

    public static /* synthetic */ void getFlagResName$annotations() {
    }

    @SerialName("identifiers")
    public static /* synthetic */ void getIdentifiers$annotations() {
    }

    @SerialName(ExifInterface.TAG_RW2_ISO)
    public static /* synthetic */ void getIso$annotations() {
    }

    @SerialName("name")
    public static /* synthetic */ void getName$annotations() {
    }

    @SerialName("isIdentifierRequired")
    public static /* synthetic */ void isIdentifierRequired$annotations() {
    }

    /* compiled from: Nationality.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/Nationality$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/Nationality;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Nationality> serializer() {
            return Nationality$$serializer.INSTANCE;
        }
    }

    public Nationality() {
        this.mFlagResId = -1;
    }

    public /* synthetic */ Nationality(int i, String str, String str2, Identifier[] identifierArr, boolean z, String str3, int i2, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.name = null;
        } else {
            this.name = str;
        }
        if ((i & 2) == 0) {
            this.iso = null;
        } else {
            this.iso = str2;
        }
        if ((i & 4) == 0) {
            this.identifiers = null;
        } else {
            this.identifiers = identifierArr;
        }
        if ((i & 8) == 0) {
            this.isIdentifierRequired = false;
        } else {
            this.isIdentifierRequired = z;
        }
        if ((i & 16) == 0) {
            this.mLabel = null;
        } else {
            this.mLabel = str3;
        }
        if ((i & 32) == 0) {
            this.mFlagResId = -1;
        } else {
            this.mFlagResId = i2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(Nationality self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.name != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.name);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.iso != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.iso);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.identifiers != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.identifiers);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.isIdentifierRequired) {
            output.encodeBooleanElement(serialDesc, 3, self.isIdentifierRequired);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.mLabel != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.mLabel);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.mFlagResId == -1) {
            return;
        }
        output.encodeIntElement(serialDesc, 5, self.mFlagResId);
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
        this.mLabel = null;
    }

    public final String getIso() {
        return this.iso;
    }

    public final void setIso(String str) {
        this.iso = str;
    }

    public final Identifier[] getIdentifiers() {
        return this.identifiers;
    }

    public final void setIdentifiers(Identifier[] identifierArr) {
        this.identifiers = identifierArr;
    }

    /* renamed from: isIdentifierRequired, reason: from getter */
    public final boolean getIsIdentifierRequired() {
        return this.isIdentifierRequired;
    }

    public final void setIdentifierRequired(boolean z) {
        this.isIdentifierRequired = z;
    }

    public final String getMLabel() {
        return this.mLabel;
    }

    public final void setMLabel(String str) {
        this.mLabel = str;
    }

    public final void setFlagResId(int resId) {
        this.mFlagResId = resId;
    }

    /* renamed from: getFlagResId, reason: from getter */
    public final int getMFlagResId() {
        return this.mFlagResId;
    }

    public final String getFlagResName() {
        String str;
        String str2 = this.iso;
        if (str2 != null) {
            str = str2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(str, "toLowerCase(...)");
        } else {
            str = null;
        }
        return "flag_" + str;
    }

    public final boolean isValid() {
        Identifier[] identifierArr = this.identifiers;
        if (identifierArr != null) {
            if (this.isIdentifierRequired || identifierArr.length != 0) {
                if (!(identifierArr.length == 0)) {
                    for (Identifier identifier : identifierArr) {
                        if (isValid(identifier)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean isValid(Identifier identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return (!this.isIdentifierRequired && Intrinsics.areEqual(identifier.getValue(), Identifier.NOT_PROVIDED)) || identifier.isValid();
    }

    public static /* synthetic */ Map getPutBody$default(Nationality nationality, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return nationality.getPutBody(z);
    }

    public final Map<String, Object> getPutBody(boolean withIdentifiers) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(ExifInterface.TAG_RW2_ISO, this.iso);
        if (withIdentifiers) {
            linkedHashMap.put("identifiers", Identifier.INSTANCE.getPutBody(this.identifiers));
        }
        return linkedHashMap;
    }

    /* compiled from: Nationality.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 )2\u00020\u0001:\u0002)*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BC\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0002\u0010\rJ\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001dJ\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010 J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R&\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R&\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R&\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R&\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012¨\u0006+"}, d2 = {"Lcom/moneyfarm/data/legacy/Nationality$Identifier;", "", "<init>", "()V", "seen0", "", "name", "", "validation", "type", "value", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getName$annotations", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getValidation$annotations", "getValidation", "setValidation", "getType$annotations", "getType", "setType", "getValue$annotations", "getValue", "setValue", "needsUpdate", "", "isValid", "getPutBody", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Companion", "$serializer", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final class Identifier {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final String NOT_PROVIDED = "NOT_PROVIDED";

        @SerializedName("name")
        private String name;

        @SerializedName("type")
        private String type;

        @SerializedName("validation")
        private String validation;

        @SerializedName("value")
        private String value;

        @SerialName("name")
        public static /* synthetic */ void getName$annotations() {
        }

        @SerialName("type")
        public static /* synthetic */ void getType$annotations() {
        }

        @SerialName("validation")
        public static /* synthetic */ void getValidation$annotations() {
        }

        @SerialName("value")
        public static /* synthetic */ void getValue$annotations() {
        }

        public Identifier() {
        }

        public /* synthetic */ Identifier(int i, String str, String str2, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.name = null;
            } else {
                this.name = str;
            }
            if ((i & 2) == 0) {
                this.validation = null;
            } else {
                this.validation = str2;
            }
            if ((i & 4) == 0) {
                this.type = null;
            } else {
                this.type = str3;
            }
            if ((i & 8) == 0) {
                this.value = null;
            } else {
                this.value = str4;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Identifier self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.name != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.name);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.validation != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.validation);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.type != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.type);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.value == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.value);
        }

        /* compiled from: Nationality.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ/\u0010\u0006\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00070\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\f¢\u0006\u0002\u0010\rJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/data/legacy/Nationality$Identifier$Companion;", "", "<init>", "()V", Identifier.NOT_PROVIDED, "", "getPutBody", "", "item", "Lcom/moneyfarm/data/legacy/Nationality$Identifier;", "", "items", "", "([Lcom/moneyfarm/data/legacy/Nationality$Identifier;)Ljava/util/List;", "serializer", "Lkotlinx/serialization/KSerializer;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Identifier> serializer() {
                return Nationality$Identifier$$serializer.INSTANCE;
            }

            public final Map<String, Object> getPutBody(Identifier item) {
                Intrinsics.checkNotNullParameter(item, "item");
                return MapsKt.mapOf(TuplesKt.to("type", item.getType()), TuplesKt.to("value", item.getValue()));
            }

            public final List<Map<String, Object>> getPutBody(Identifier[] items) {
                ArrayList arrayList = new ArrayList();
                if (items != null) {
                    if (!(items.length == 0)) {
                        Iterator it = ArrayIteratorKt.iterator(items);
                        while (it.hasNext()) {
                            arrayList.add(getPutBody((Identifier) it.next()));
                        }
                    }
                }
                return arrayList;
            }
        }

        public final String getName() {
            return this.name;
        }

        public final void setName(String str) {
            this.name = str;
        }

        public final String getValidation() {
            return this.validation;
        }

        public final void setValidation(String str) {
            this.validation = str;
        }

        public final String getType() {
            return this.type;
        }

        public final void setType(String str) {
            this.type = str;
        }

        public final String getValue() {
            return this.value;
        }

        public final void setValue(String str) {
            this.value = str;
        }

        public final boolean needsUpdate() {
            String str = this.value;
            boolean z = false;
            if (str != null && !StringsKt.isBlank(str)) {
                z = true;
            }
            return !z;
        }

        public final boolean isValid() {
            String str = this.value;
            return str != null && (StringsKt.isBlank(str) ^ true) && read.isValid(this.value, this.validation);
        }

        public final Map<String, Object> getPutBody() {
            return INSTANCE.getPutBody(this);
        }
    }

    /* compiled from: Nationality.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010\f\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/moneyfarm/data/legacy/Nationality$Response;", "", "<init>", "()V", "nationalities", "", "Lcom/moneyfarm/data/legacy/Nationality;", "getNationalities$annotations", "getNationalities", "()[Lcom/moneyfarm/data/legacy/Nationality;", "setNationalities", "([Lcom/moneyfarm/data/legacy/Nationality;)V", "[Lcom/moneyfarm/data/legacy/Nationality;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Response {

        @SerializedName("citizenships")
        private Nationality[] nationalities;

        @SerialName("citizenships")
        public static /* synthetic */ void getNationalities$annotations() {
        }

        public final Nationality[] getNationalities() {
            return this.nationalities;
        }

        public final void setNationalities(Nationality[] nationalityArr) {
            this.nationalities = nationalityArr;
        }
    }
}
