package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.rudderstack.android.sdk.core.MessageType;
import defpackage.read;
import io.sentry.SentryLockReason;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: SippPensionProvider.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 52\u00020\u0001:\u00045678B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BW\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0002\u0010\u0011J%\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0001¢\u0006\u0002\b4R&\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R&\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R$\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00078F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R&\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R&\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010)\u0012\u0004\b$\u0010\u0003\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0011\u0010*\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u00069"}, d2 = {"Lcom/moneyfarm/data/legacy/SippPensionProvider;", "", "<init>", "()V", "seen0", "", "id", "", "name", "normalizedLowercaseName", "supportedSubmissionType", SentryLockReason.JsonKeys.ADDRESS, "Lcom/moneyfarm/data/legacy/SippPensionProvider$SippPensionProviderAddress;", "mSupportAutomatedTransfer", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/legacy/SippPensionProvider$SippPensionProviderAddress;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getName$annotations", "getName", "setName", "value", "getNormalizedLowercaseName", "getSupportedSubmissionType$annotations", "getSupportedSubmissionType", "setSupportedSubmissionType", "getAddress$annotations", "getAddress", "()Lcom/moneyfarm/data/legacy/SippPensionProvider$SippPensionProviderAddress;", "setAddress", "(Lcom/moneyfarm/data/legacy/SippPensionProvider$SippPensionProviderAddress;)V", "getMSupportAutomatedTransfer$annotations", "getMSupportAutomatedTransfer", "()Ljava/lang/Boolean;", "setMSupportAutomatedTransfer", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "supportAutomatedTransfer", "getSupportAutomatedTransfer", "()Z", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Companion", "SippPensionProviderAddress", "Response", "$serializer", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final class SippPensionProvider {
    public static final String CUSTOM_PROVIDER = "CUSTOM_PROVIDER";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName(SentryLockReason.JsonKeys.ADDRESS)
    private SippPensionProviderAddress address;

    @SerializedName("id")
    private String id;

    @SerializedName("supportAutomatedTransfer")
    private Boolean mSupportAutomatedTransfer;

    @SerializedName("name")
    private String name;
    private String normalizedLowercaseName;

    @SerializedName("supportedSubmissionType")
    private String supportedSubmissionType;

    @SerialName(SentryLockReason.JsonKeys.ADDRESS)
    public static /* synthetic */ void getAddress$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("supportAutomatedTransfer")
    public static /* synthetic */ void getMSupportAutomatedTransfer$annotations() {
    }

    @SerialName("name")
    public static /* synthetic */ void getName$annotations() {
    }

    @SerialName("supportedSubmissionType")
    public static /* synthetic */ void getSupportedSubmissionType$annotations() {
    }

    public SippPensionProvider() {
    }

    public /* synthetic */ SippPensionProvider(int i, String str, String str2, String str3, String str4, SippPensionProviderAddress sippPensionProviderAddress, Boolean bool, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i & 2) == 0) {
            this.name = null;
        } else {
            this.name = str2;
        }
        if ((i & 4) == 0) {
            this.normalizedLowercaseName = null;
        } else {
            this.normalizedLowercaseName = str3;
        }
        if ((i & 8) == 0) {
            this.supportedSubmissionType = null;
        } else {
            this.supportedSubmissionType = str4;
        }
        if ((i & 16) == 0) {
            this.address = null;
        } else {
            this.address = sippPensionProviderAddress;
        }
        if ((i & 32) == 0) {
            this.mSupportAutomatedTransfer = null;
        } else {
            this.mSupportAutomatedTransfer = bool;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(SippPensionProvider self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.name != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.name);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.getNormalizedLowercaseName() != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.getNormalizedLowercaseName());
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.supportedSubmissionType != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.supportedSubmissionType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.address != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, SippPensionProvider$SippPensionProviderAddress$$serializer.INSTANCE, self.address);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.mSupportAutomatedTransfer == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 5, BooleanSerializer.INSTANCE, self.mSupportAutomatedTransfer);
    }

    /* compiled from: SippPensionProvider.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/legacy/SippPensionProvider$Companion;", "", "<init>", "()V", SippPensionProvider.CUSTOM_PROVIDER, "", "custom", "Lcom/moneyfarm/data/legacy/SippPensionProvider;", TransferOnlyRoute.ARG_PROVIDER_NAME, "serializer", "Lkotlinx/serialization/KSerializer;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SippPensionProvider> serializer() {
            return SippPensionProvider$$serializer.INSTANCE;
        }

        public static /* synthetic */ SippPensionProvider custom$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.custom(str);
        }

        public final SippPensionProvider custom(String providerName) {
            SippPensionProvider sippPensionProvider = new SippPensionProvider();
            sippPensionProvider.setId(SippPensionProvider.CUSTOM_PROVIDER);
            sippPensionProvider.setName(providerName);
            return sippPensionProvider;
        }
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final String getNormalizedLowercaseName() {
        String str = this.normalizedLowercaseName;
        if (str != null) {
            return str;
        }
        String str2 = this.name;
        if (str2 == null) {
            return null;
        }
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String normalize = read.normalize(lowerCase);
        this.normalizedLowercaseName = normalize;
        return normalize;
    }

    public final String getSupportedSubmissionType() {
        return this.supportedSubmissionType;
    }

    public final void setSupportedSubmissionType(String str) {
        this.supportedSubmissionType = str;
    }

    public final SippPensionProviderAddress getAddress() {
        return this.address;
    }

    public final void setAddress(SippPensionProviderAddress sippPensionProviderAddress) {
        this.address = sippPensionProviderAddress;
    }

    public final Boolean getMSupportAutomatedTransfer() {
        return this.mSupportAutomatedTransfer;
    }

    public final void setMSupportAutomatedTransfer(Boolean bool) {
        this.mSupportAutomatedTransfer = bool;
    }

    /* compiled from: SippPensionProvider.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 )2\u00020\u0001:\u0002()B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BM\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0002\u0010\u000eJ%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R&\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R&\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R&\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R&\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R&\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013¨\u0006*"}, d2 = {"Lcom/moneyfarm/data/legacy/SippPensionProvider$SippPensionProviderAddress;", "", "<init>", "()V", "seen0", "", "line1", "", "line2", "line3", "postCode", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getLine1$annotations", "getLine1", "()Ljava/lang/String;", "setLine1", "(Ljava/lang/String;)V", "getLine2$annotations", "getLine2", "setLine2", "getLine3$annotations", "getLine3", "setLine3", "getPostCode$annotations", "getPostCode", "setPostCode", "getCountryCode$annotations", "getCountryCode", "setCountryCode", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final class SippPensionProviderAddress {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName(RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE)
        private String countryCode;

        @SerializedName("line1")
        private String line1;

        @SerializedName("line2")
        private String line2;

        @SerializedName("line3")
        private String line3;

        @SerializedName("postCode")
        private String postCode;

        @SerialName(RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE)
        public static /* synthetic */ void getCountryCode$annotations() {
        }

        @SerialName("line1")
        public static /* synthetic */ void getLine1$annotations() {
        }

        @SerialName("line2")
        public static /* synthetic */ void getLine2$annotations() {
        }

        @SerialName("line3")
        public static /* synthetic */ void getLine3$annotations() {
        }

        @SerialName("postCode")
        public static /* synthetic */ void getPostCode$annotations() {
        }

        /* compiled from: SippPensionProvider.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/SippPensionProvider$SippPensionProviderAddress$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/SippPensionProvider$SippPensionProviderAddress;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<SippPensionProviderAddress> serializer() {
                return SippPensionProvider$SippPensionProviderAddress$$serializer.INSTANCE;
            }
        }

        public SippPensionProviderAddress() {
        }

        public /* synthetic */ SippPensionProviderAddress(int i, String str, String str2, String str3, String str4, String str5, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.line1 = null;
            } else {
                this.line1 = str;
            }
            if ((i & 2) == 0) {
                this.line2 = null;
            } else {
                this.line2 = str2;
            }
            if ((i & 4) == 0) {
                this.line3 = null;
            } else {
                this.line3 = str3;
            }
            if ((i & 8) == 0) {
                this.postCode = null;
            } else {
                this.postCode = str4;
            }
            if ((i & 16) == 0) {
                this.countryCode = null;
            } else {
                this.countryCode = str5;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(SippPensionProviderAddress self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.line1 != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.line1);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.line2 != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.line2);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.line3 != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.line3);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.postCode != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.postCode);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.countryCode == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.countryCode);
        }

        public final String getLine1() {
            return this.line1;
        }

        public final void setLine1(String str) {
            this.line1 = str;
        }

        public final String getLine2() {
            return this.line2;
        }

        public final void setLine2(String str) {
            this.line2 = str;
        }

        public final String getLine3() {
            return this.line3;
        }

        public final void setLine3(String str) {
            this.line3 = str;
        }

        public final String getPostCode() {
            return this.postCode;
        }

        public final void setPostCode(String str) {
            this.postCode = str;
        }

        public final String getCountryCode() {
            return this.countryCode;
        }

        public final void setCountryCode(String str) {
            this.countryCode = str;
        }
    }

    public final boolean getSupportAutomatedTransfer() {
        Boolean bool = this.mSupportAutomatedTransfer;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* compiled from: SippPensionProvider.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u001c\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010\u000b\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR(\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010\u000b\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\nR\u0011\u0010\u0013\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000eR0\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010\u001d\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u001e\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010%\u0012\u0004\b \u0010\u0003\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0011\u0010&\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b'\u0010(R(\u0010)\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010%\u0012\u0004\b*\u0010\u0003\u001a\u0004\b+\u0010\"\"\u0004\b,\u0010$R\u0011\u0010-\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b.\u0010(R(\u0010/\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010%\u0012\u0004\b0\u0010\u0003\u001a\u0004\b1\u0010\"\"\u0004\b2\u0010$R\u0011\u00103\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b4\u0010(R(\u00105\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010%\u0012\u0004\b6\u0010\u0003\u001a\u0004\b7\u0010\"\"\u0004\b8\u0010$R\u0011\u00109\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b:\u0010(¨\u0006;"}, d2 = {"Lcom/moneyfarm/data/legacy/SippPensionProvider$Response;", "", "<init>", "()V", "mHasNext", "", "getMHasNext$annotations", "getMHasNext", "()Ljava/lang/Boolean;", "setMHasNext", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "hasNext", "getHasNext", "()Z", "mHasPrev", "getMHasPrev$annotations", "getMHasPrev", "setMHasPrev", "hasPrev", "getHasPrev", "items", "", "Lcom/moneyfarm/data/legacy/SippPensionProvider;", "getItems$annotations", "getItems", "()[Lcom/moneyfarm/data/legacy/SippPensionProvider;", "setItems", "([Lcom/moneyfarm/data/legacy/SippPensionProvider;)V", "[Lcom/moneyfarm/data/legacy/SippPensionProvider;", "mPageCount", "", "getMPageCount$annotations", "getMPageCount", "()Ljava/lang/Integer;", "setMPageCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "pageCount", "getPageCount", "()I", "mRpp", "getMRpp$annotations", "getMRpp", "setMRpp", "rpp", "getRpp", "mPage", "getMPage$annotations", "getMPage", "setMPage", MessageType.PAGE, "getPage", "mRowCount", "getMRowCount$annotations", "getMRowCount", "setMRowCount", "rowCount", "getRowCount", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Response {

        @SerializedName("items")
        private SippPensionProvider[] items;

        @SerializedName("hasNext")
        private Boolean mHasNext;

        @SerializedName("hasPrev")
        private Boolean mHasPrev;

        @SerializedName(MessageType.PAGE)
        private Integer mPage;

        @SerializedName("pageCount")
        private Integer mPageCount;

        @SerializedName("rowCount")
        private Integer mRowCount;

        @SerializedName("rpp")
        private Integer mRpp;

        @SerialName("items")
        public static /* synthetic */ void getItems$annotations() {
        }

        @SerialName("hasNext")
        public static /* synthetic */ void getMHasNext$annotations() {
        }

        @SerialName("hasPrev")
        public static /* synthetic */ void getMHasPrev$annotations() {
        }

        @SerialName(MessageType.PAGE)
        public static /* synthetic */ void getMPage$annotations() {
        }

        @SerialName("pageCount")
        public static /* synthetic */ void getMPageCount$annotations() {
        }

        @SerialName("rowCount")
        public static /* synthetic */ void getMRowCount$annotations() {
        }

        @SerialName("rpp")
        public static /* synthetic */ void getMRpp$annotations() {
        }

        public final Boolean getMHasNext() {
            return this.mHasNext;
        }

        public final void setMHasNext(Boolean bool) {
            this.mHasNext = bool;
        }

        public final boolean getHasNext() {
            Boolean bool = this.mHasNext;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public final Boolean getMHasPrev() {
            return this.mHasPrev;
        }

        public final void setMHasPrev(Boolean bool) {
            this.mHasPrev = bool;
        }

        public final boolean getHasPrev() {
            Boolean bool = this.mHasPrev;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public final SippPensionProvider[] getItems() {
            return this.items;
        }

        public final void setItems(SippPensionProvider[] sippPensionProviderArr) {
            this.items = sippPensionProviderArr;
        }

        public final Integer getMPageCount() {
            return this.mPageCount;
        }

        public final void setMPageCount(Integer num) {
            this.mPageCount = num;
        }

        public final int getPageCount() {
            Integer num = this.mPageCount;
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        public final Integer getMRpp() {
            return this.mRpp;
        }

        public final void setMRpp(Integer num) {
            this.mRpp = num;
        }

        public final int getRpp() {
            Integer num = this.mRpp;
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        public final Integer getMPage() {
            return this.mPage;
        }

        public final void setMPage(Integer num) {
            this.mPage = num;
        }

        public final int getPage() {
            Integer num = this.mPage;
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        public final Integer getMRowCount() {
            return this.mRowCount;
        }

        public final void setMRowCount(Integer num) {
            this.mRowCount = num;
        }

        public final int getRowCount() {
            Integer num = this.mRowCount;
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
    }
}
