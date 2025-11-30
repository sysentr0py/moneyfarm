package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.legacy.ISAProvider;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.rudderstack.android.sdk.core.MessageType;
import defpackage.read;
import io.sentry.protocol.Request;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: ISAProvider.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0003%&'B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000f¨\u0006("}, d2 = {"Lcom/moneyfarm/data/legacy/ISAProvider;", "Ljava/io/Serializable;", "id", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getName$annotations", "getName", "normalizedLowercaseName", "getNormalizedLowercaseName", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Companion", "Response", "$serializer", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class ISAProvider implements java.io.Serializable {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String NOT_LISTED_PROVIDER = "NOT_LISTED_PROVIDER";

    @SerializedName("id")
    private final String id;

    @SerializedName("name")
    private final String name;

    /* JADX WARN: Multi-variable type inference failed */
    public ISAProvider() {
        this((String) null, (String) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ ISAProvider copy$default(ISAProvider iSAProvider, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = iSAProvider.id;
        }
        if ((i & 2) != 0) {
            str2 = iSAProvider.name;
        }
        return iSAProvider.copy(str, str2);
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("name")
    public static /* synthetic */ void getName$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final ISAProvider copy(String id, String name) {
        return new ISAProvider(id, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ISAProvider)) {
            return false;
        }
        ISAProvider iSAProvider = (ISAProvider) other;
        return Intrinsics.areEqual(this.id, iSAProvider.id) && Intrinsics.areEqual(this.name, iSAProvider.name);
    }

    public int hashCode() {
        String str = this.id;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ISAProvider(id=" + this.id + ", name=" + this.name + ")";
    }

    public /* synthetic */ ISAProvider(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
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
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(ISAProvider self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.id);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 1) && self.name == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.name);
    }

    public ISAProvider(String str, String str2) {
        this.id = str;
        this.name = str2;
    }

    public /* synthetic */ ISAProvider(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNormalizedLowercaseName() {
        String str = this.name;
        if (str == null) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase != null) {
            return read.normalize(lowerCase);
        }
        return null;
    }

    /* compiled from: ISAProvider.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/legacy/ISAProvider$Companion;", "", "<init>", "()V", ISAProvider.NOT_LISTED_PROVIDER, "", "custom", "Lcom/moneyfarm/data/legacy/ISAProvider;", TransferOnlyRoute.ARG_PROVIDER_NAME, "serializer", "Lkotlinx/serialization/KSerializer;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ISAProvider> serializer() {
            return ISAProvider$$serializer.INSTANCE;
        }

        public static /* synthetic */ ISAProvider custom$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.custom(str);
        }

        public final ISAProvider custom(String providerName) {
            return new ISAProvider(ISAProvider.NOT_LISTED_PROVIDER, providerName);
        }
    }

    /* compiled from: ISAProvider.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 F2\u00020\u0001:\u0002EFBc\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eBi\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0012J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010.J\u0013\u00100\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\tHÂ\u0003¢\u0006\u0002\u00102J\u0010\u00103\u001a\u0004\u0018\u00010\tHÂ\u0003¢\u0006\u0002\u00102J\u0010\u00104\u001a\u0004\u0018\u00010\tHÂ\u0003¢\u0006\u0002\u00102J\u0010\u00105\u001a\u0004\u0018\u00010\tHÂ\u0003¢\u0006\u0002\u00102Jj\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u00020\u00032\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\tHÖ\u0001J\t\u0010;\u001a\u00020<HÖ\u0001J%\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u00002\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0001¢\u0006\u0002\bDR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\n\n\u0002\u0010\u0015\u0012\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\n\n\u0002\u0010\u0015\u0012\u0004\b\u0016\u0010\u0014R&\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0002X\u0083\u0004¢\u0006\n\n\u0002\u0010\u001b\u0012\u0004\b\u001a\u0010\u0014R\u001a\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0083\u0004¢\u0006\n\n\u0002\u0010\u001b\u0012\u0004\b\u001c\u0010\u0014R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0002X\u0083\u0004¢\u0006\n\n\u0002\u0010\u001b\u0012\u0004\b\u001d\u0010\u0014R\u001a\u0010\f\u001a\u0004\u0018\u00010\t8\u0002X\u0083\u0004¢\u0006\n\n\u0002\u0010\u001b\u0012\u0004\b\u001e\u0010\u0014R\u0011\u0010\u001f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b#\u0010!R\u0011\u0010$\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b(\u0010&R\u0011\u0010)\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b*\u0010&R\u0011\u0010+\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b,\u0010&¨\u0006G"}, d2 = {"Lcom/moneyfarm/data/legacy/ISAProvider$Response;", "", "mHasNext", "", "mHasPrev", "items", "", "Lcom/moneyfarm/data/legacy/ISAProvider;", "mPageCount", "", "mRpp", "mPage", "mRowCount", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMHasNext$annotations", "()V", "Ljava/lang/Boolean;", "getMHasPrev$annotations", "getItems$annotations", "getItems", "()Ljava/util/List;", "getMPageCount$annotations", "Ljava/lang/Integer;", "getMRpp$annotations", "getMPage$annotations", "getMRowCount$annotations", "hasNext", "getHasNext", "()Z", "hasPrev", "getHasPrev", "pageCount", "getPageCount", "()I", "rpp", "getRpp", MessageType.PAGE, "getPage", "rowCount", "getRowCount", "component1", "()Ljava/lang/Boolean;", "component2", "component3", "component4", "()Ljava/lang/Integer;", "component5", "component6", "component7", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/moneyfarm/data/legacy/ISAProvider$Response;", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Response {

        @SerializedName("items")
        private final List<ISAProvider> items;

        @SerializedName("hasNext")
        private final Boolean mHasNext;

        @SerializedName("hasPrev")
        private final Boolean mHasPrev;

        @SerializedName(MessageType.PAGE)
        private final Integer mPage;

        @SerializedName("pageCount")
        private final Integer mPageCount;

        @SerializedName("rowCount")
        private final Integer mRowCount;

        @SerializedName("rpp")
        private final Integer mRpp;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.ISAProvider$Response$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = ISAProvider.Response._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), null, null, null, null};

        public Response() {
            this((Boolean) null, (Boolean) null, (List) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, 127, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(BuiltinSerializersKt.getNullable(ISAProvider$$serializer.INSTANCE));
        }

        /* renamed from: component1, reason: from getter */
        private final Boolean getMHasNext() {
            return this.mHasNext;
        }

        /* renamed from: component2, reason: from getter */
        private final Boolean getMHasPrev() {
            return this.mHasPrev;
        }

        /* renamed from: component4, reason: from getter */
        private final Integer getMPageCount() {
            return this.mPageCount;
        }

        /* renamed from: component5, reason: from getter */
        private final Integer getMRpp() {
            return this.mRpp;
        }

        /* renamed from: component6, reason: from getter */
        private final Integer getMPage() {
            return this.mPage;
        }

        /* renamed from: component7, reason: from getter */
        private final Integer getMRowCount() {
            return this.mRowCount;
        }

        public static /* synthetic */ Response copy$default(Response response, Boolean bool, Boolean bool2, List list, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = response.mHasNext;
            }
            if ((i & 2) != 0) {
                bool2 = response.mHasPrev;
            }
            if ((i & 4) != 0) {
                list = response.items;
            }
            if ((i & 8) != 0) {
                num = response.mPageCount;
            }
            if ((i & 16) != 0) {
                num2 = response.mRpp;
            }
            if ((i & 32) != 0) {
                num3 = response.mPage;
            }
            if ((i & 64) != 0) {
                num4 = response.mRowCount;
            }
            Integer num5 = num3;
            Integer num6 = num4;
            Integer num7 = num2;
            List list2 = list;
            return response.copy(bool, bool2, list2, num, num7, num5, num6);
        }

        @SerialName("items")
        public static /* synthetic */ void getItems$annotations() {
        }

        @SerialName("hasNext")
        private static /* synthetic */ void getMHasNext$annotations() {
        }

        @SerialName("hasPrev")
        private static /* synthetic */ void getMHasPrev$annotations() {
        }

        @SerialName(MessageType.PAGE)
        private static /* synthetic */ void getMPage$annotations() {
        }

        @SerialName("pageCount")
        private static /* synthetic */ void getMPageCount$annotations() {
        }

        @SerialName("rowCount")
        private static /* synthetic */ void getMRowCount$annotations() {
        }

        @SerialName("rpp")
        private static /* synthetic */ void getMRpp$annotations() {
        }

        public final List<ISAProvider> component3() {
            return this.items;
        }

        public final Response copy(Boolean mHasNext, Boolean mHasPrev, List<ISAProvider> items, Integer mPageCount, Integer mRpp, Integer mPage, Integer mRowCount) {
            return new Response(mHasNext, mHasPrev, items, mPageCount, mRpp, mPage, mRowCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Response)) {
                return false;
            }
            Response response = (Response) other;
            return Intrinsics.areEqual(this.mHasNext, response.mHasNext) && Intrinsics.areEqual(this.mHasPrev, response.mHasPrev) && Intrinsics.areEqual(this.items, response.items) && Intrinsics.areEqual(this.mPageCount, response.mPageCount) && Intrinsics.areEqual(this.mRpp, response.mRpp) && Intrinsics.areEqual(this.mPage, response.mPage) && Intrinsics.areEqual(this.mRowCount, response.mRowCount);
        }

        public int hashCode() {
            Boolean bool = this.mHasNext;
            int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.mHasPrev;
            int hashCode2 = (hashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            List<ISAProvider> list = this.items;
            int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            Integer num = this.mPageCount;
            int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.mRpp;
            int hashCode5 = (hashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.mPage;
            int hashCode6 = (hashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Integer num4 = this.mRowCount;
            return hashCode6 + (num4 != null ? num4.hashCode() : 0);
        }

        public String toString() {
            return "Response(mHasNext=" + this.mHasNext + ", mHasPrev=" + this.mHasPrev + ", items=" + this.items + ", mPageCount=" + this.mPageCount + ", mRpp=" + this.mRpp + ", mPage=" + this.mPage + ", mRowCount=" + this.mRowCount + ")";
        }

        /* compiled from: ISAProvider.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/ISAProvider$Response$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/ISAProvider$Response;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Response> serializer() {
                return ISAProvider$Response$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Response(int i, Boolean bool, Boolean bool2, List list, Integer num, Integer num2, Integer num3, Integer num4, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.mHasNext = null;
            } else {
                this.mHasNext = bool;
            }
            if ((i & 2) == 0) {
                this.mHasPrev = null;
            } else {
                this.mHasPrev = bool2;
            }
            if ((i & 4) == 0) {
                this.items = null;
            } else {
                this.items = list;
            }
            if ((i & 8) == 0) {
                this.mPageCount = null;
            } else {
                this.mPageCount = num;
            }
            if ((i & 16) == 0) {
                this.mRpp = null;
            } else {
                this.mRpp = num2;
            }
            if ((i & 32) == 0) {
                this.mPage = null;
            } else {
                this.mPage = num3;
            }
            if ((i & 64) == 0) {
                this.mRowCount = null;
            } else {
                this.mRowCount = num4;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Response self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.mHasNext != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, BooleanSerializer.INSTANCE, self.mHasNext);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.mHasPrev != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, BooleanSerializer.INSTANCE, self.mHasPrev);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.items != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.items);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.mPageCount != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, IntSerializer.INSTANCE, self.mPageCount);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.mRpp != null) {
                output.encodeNullableSerializableElement(serialDesc, 4, IntSerializer.INSTANCE, self.mRpp);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 5) || self.mPage != null) {
                output.encodeNullableSerializableElement(serialDesc, 5, IntSerializer.INSTANCE, self.mPage);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 6) && self.mRowCount == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 6, IntSerializer.INSTANCE, self.mRowCount);
        }

        public Response(Boolean bool, Boolean bool2, List<ISAProvider> list, Integer num, Integer num2, Integer num3, Integer num4) {
            this.mHasNext = bool;
            this.mHasPrev = bool2;
            this.items = list;
            this.mPageCount = num;
            this.mRpp = num2;
            this.mPage = num3;
            this.mRowCount = num4;
        }

        public /* synthetic */ Response(Boolean bool, Boolean bool2, List list, Integer num, Integer num2, Integer num3, Integer num4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : num3, (i & 64) != 0 ? null : num4);
        }

        public final List<ISAProvider> getItems() {
            return this.items;
        }

        public final boolean getHasNext() {
            Boolean bool = this.mHasNext;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public final boolean getHasPrev() {
            Boolean bool = this.mHasPrev;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public final int getPageCount() {
            Integer num = this.mPageCount;
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        public final int getRpp() {
            Integer num = this.mRpp;
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        public final int getPage() {
            Integer num = this.mPage;
            if (num != null) {
                return num.intValue();
            }
            return 0;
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
