package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.Activities;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: Activities.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 *2\u00020\u0001:\u0003()*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BI\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0002\u0010\u000eJ%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R,\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010\u0019\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010\u0019\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R(\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010\u0019\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010\u0018¨\u0006+"}, d2 = {"Lcom/moneyfarm/data/publicApi/Activities;", "", "<init>", "()V", "seen0", "", "items", "", "Lcom/moneyfarm/data/publicApi/Activities$Entry;", MessageType.PAGE, "pageSize", "totalItems", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getItems$annotations", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getPage$annotations", "getPage", "()Ljava/lang/Integer;", "setPage", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPageSize$annotations", "getPageSize", "setPageSize", "getTotalItems$annotations", "getTotalItems", "setTotalItems", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Entry", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final class Activities {

    @SerializedName("items")
    private List<Entry> items;

    @SerializedName(MessageType.PAGE)
    private Integer page;

    @SerializedName("pageSize")
    private Integer pageSize;

    @SerializedName("totalItems")
    private Integer totalItems;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Activities$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = Activities._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(Activities$Entry$$serializer.INSTANCE);
    }

    @SerialName("items")
    public static /* synthetic */ void getItems$annotations() {
    }

    @SerialName(MessageType.PAGE)
    public static /* synthetic */ void getPage$annotations() {
    }

    @SerialName("pageSize")
    public static /* synthetic */ void getPageSize$annotations() {
    }

    @SerialName("totalItems")
    public static /* synthetic */ void getTotalItems$annotations() {
    }

    /* compiled from: Activities.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/Activities$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/Activities;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Activities> serializer() {
            return Activities$$serializer.INSTANCE;
        }
    }

    public Activities() {
    }

    public /* synthetic */ Activities(int i, List list, Integer num, Integer num2, Integer num3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.items = null;
        } else {
            this.items = list;
        }
        if ((i & 2) == 0) {
            this.page = null;
        } else {
            this.page = num;
        }
        if ((i & 4) == 0) {
            this.pageSize = null;
        } else {
            this.pageSize = num2;
        }
        if ((i & 8) == 0) {
            this.totalItems = null;
        } else {
            this.totalItems = num3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(Activities self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.items != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.items);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.page != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, IntSerializer.INSTANCE, self.page);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.pageSize != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.pageSize);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.totalItems == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, IntSerializer.INSTANCE, self.totalItems);
    }

    public final List<Entry> getItems() {
        return this.items;
    }

    public final void setItems(List<Entry> list) {
        this.items = list;
    }

    public final Integer getPage() {
        return this.page;
    }

    public final void setPage(Integer num) {
        this.page = num;
    }

    public final Integer getPageSize() {
        return this.pageSize;
    }

    public final void setPageSize(Integer num) {
        this.pageSize = num;
    }

    public final Integer getTotalItems() {
        return this.totalItems;
    }

    public final void setTotalItems(Integer num) {
        this.totalItems = num;
    }

    /* compiled from: Activities.kt */
    @kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 22\u00020\u0001:\u0004/012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BM\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0002\u0010\u000fJ%\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0001¢\u0006\u0002\b.R&\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R&\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R&\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR&\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010\u0014R&\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b \u0010\u0003\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0014R\u0013\u0010#\u001a\u0004\u0018\u00010$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u00063"}, d2 = {"Lcom/moneyfarm/data/publicApi/Activities$Entry;", "", "<init>", "()V", "seen0", "", "accountId", "", StringLookupFactory.KEY_DATE, "metadata", "Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata;", "portfolioId", "mType", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAccountId$annotations", "getAccountId", "()Ljava/lang/String;", "setAccountId", "(Ljava/lang/String;)V", "getDate$annotations", "getDate", "setDate", "getMetadata$annotations", "getMetadata", "()Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata;", "setMetadata", "(Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata;)V", "getPortfolioId$annotations", "getPortfolioId", "setPortfolioId", "getMType$annotations", "getMType", "setMType", "type", "Lcom/moneyfarm/data/publicApi/Activities$Entry$Type;", "getType", "()Lcom/moneyfarm/data/publicApi/Activities$Entry$Type;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Type", "Metadata", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final class Entry {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("accountId")
        private String accountId;

        @SerializedName(StringLookupFactory.KEY_DATE)
        private String date;

        @SerializedName("type")
        private String mType;

        @SerializedName("metadata")
        private Metadata metadata;

        @SerializedName("portfolioId")
        private String portfolioId;

        @SerialName("accountId")
        public static /* synthetic */ void getAccountId$annotations() {
        }

        @SerialName(StringLookupFactory.KEY_DATE)
        public static /* synthetic */ void getDate$annotations() {
        }

        @SerialName("type")
        public static /* synthetic */ void getMType$annotations() {
        }

        @SerialName("metadata")
        public static /* synthetic */ void getMetadata$annotations() {
        }

        @SerialName("portfolioId")
        public static /* synthetic */ void getPortfolioId$annotations() {
        }

        /* compiled from: Activities.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/Activities$Entry$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/Activities$Entry;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Entry> serializer() {
                return Activities$Entry$$serializer.INSTANCE;
            }
        }

        public Entry() {
        }

        public /* synthetic */ Entry(int i, String str, String str2, Metadata metadata, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.accountId = null;
            } else {
                this.accountId = str;
            }
            if ((i & 2) == 0) {
                this.date = null;
            } else {
                this.date = str2;
            }
            if ((i & 4) == 0) {
                this.metadata = null;
            } else {
                this.metadata = metadata;
            }
            if ((i & 8) == 0) {
                this.portfolioId = null;
            } else {
                this.portfolioId = str3;
            }
            if ((i & 16) == 0) {
                this.mType = null;
            } else {
                this.mType = str4;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Entry self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.accountId != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.accountId);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.date != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.date);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.metadata != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, Activities$Entry$Metadata$$serializer.INSTANCE, self.metadata);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.portfolioId != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.portfolioId);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.mType == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.mType);
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: Activities.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/publicApi/Activities$Entry$Type;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "CashFlow", "Trade", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Type implements KeyEnum {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Type[] $VALUES;
            public static final Type CashFlow = new Type("CashFlow", 0, "cash-flow");
            public static final Type Trade = new Type("Trade", 1, "trade");
            private final String key;

            private static final /* synthetic */ Type[] $values() {
                return new Type[]{CashFlow, Trade};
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

        public final String getAccountId() {
            return this.accountId;
        }

        public final void setAccountId(String str) {
            this.accountId = str;
        }

        public final String getDate() {
            return this.date;
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public final Metadata getMetadata() {
            return this.metadata;
        }

        public final void setMetadata(Metadata metadata) {
            this.metadata = metadata;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final void setPortfolioId(String str) {
            this.portfolioId = str;
        }

        public final String getMType() {
            return this.mType;
        }

        public final void setMType(String str) {
            this.mType = str;
        }

        /* compiled from: Activities.kt */
        @kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 m2\u00020\u0001:\u0007ghijklmB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B±\u0001\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0002\u0010\u001dJ%\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020\u00002\u0006\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020eH\u0001¢\u0006\u0002\bfR&\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R&\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b#\u0010\u0003\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R&\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b(\u0010\u0003\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R&\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b+\u0010\u0003\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R&\u0010\r\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b0\u0010\u0003\u001a\u0004\b1\u0010%\"\u0004\b2\u0010'R&\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b3\u0010\u0003\u001a\u0004\b4\u0010%\"\u0004\b5\u0010'R&\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b6\u0010\u0003\u001a\u0004\b7\u0010%\"\u0004\b8\u0010'R&\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b9\u0010\u0003\u001a\u0004\b:\u0010 \"\u0004\b;\u0010\"R&\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b<\u0010\u0003\u001a\u0004\b=\u0010 \"\u0004\b>\u0010\"R&\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b?\u0010\u0003\u001a\u0004\b@\u0010%\"\u0004\bA\u0010'R\u0013\u0010B\u001a\u0004\u0018\u00010C8F¢\u0006\u0006\u001a\u0004\bD\u0010ER&\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bF\u0010\u0003\u001a\u0004\bG\u0010%\"\u0004\bH\u0010'R\u0013\u0010I\u001a\u0004\u0018\u00010J8F¢\u0006\u0006\u001a\u0004\bK\u0010LR&\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bM\u0010\u0003\u001a\u0004\bN\u0010%\"\u0004\bO\u0010'R&\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bP\u0010\u0003\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR&\u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bU\u0010\u0003\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR&\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bZ\u0010\u0003\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^¨\u0006n"}, d2 = {"Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata;", "", "<init>", "()V", "seen0", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "currency", "", StringLookupFactory.KEY_DATE, "fxRate", "", "instrumentName", "instrumentId", "isin", "price", "quantity", "mType", "mSide", "valueDate", "priceUnit", "Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$PriceUnit;", "reason", "Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$ReasonType;", "subReason", "Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$SubReasonType;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$PriceUnit;Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$ReasonType;Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$SubReasonType;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAmount$annotations", "getAmount", "()Ljava/math/BigDecimal;", "setAmount", "(Ljava/math/BigDecimal;)V", "getCurrency$annotations", "getCurrency", "()Ljava/lang/String;", "setCurrency", "(Ljava/lang/String;)V", "getDate$annotations", "getDate", "setDate", "getFxRate$annotations", "getFxRate", "()Ljava/lang/Number;", "setFxRate", "(Ljava/lang/Number;)V", "getInstrumentName$annotations", "getInstrumentName", "setInstrumentName", "getInstrumentId$annotations", "getInstrumentId", "setInstrumentId", "getIsin$annotations", "getIsin", "setIsin", "getPrice$annotations", "getPrice", "setPrice", "getQuantity$annotations", "getQuantity", "setQuantity", "getMType$annotations", "getMType", "setMType", "type", "Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$Type;", "getType", "()Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$Type;", "getMSide$annotations", "getMSide", "setMSide", "side", "Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$Side;", "getSide", "()Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$Side;", "getValueDate$annotations", "getValueDate", "setValueDate", "getPriceUnit$annotations", "getPriceUnit", "()Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$PriceUnit;", "setPriceUnit", "(Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$PriceUnit;)V", "getReason$annotations", "getReason", "()Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$ReasonType;", "setReason", "(Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$ReasonType;)V", "getSubReason$annotations", "getSubReason", "()Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$SubReasonType;", "setSubReason", "(Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$SubReasonType;)V", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Type", "Side", "PriceUnit", "ReasonType", "SubReasonType", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final class Metadata {

            @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
            private BigDecimal amount;

            @SerializedName("currency")
            private String currency;

            @SerializedName(StringLookupFactory.KEY_DATE)
            private String date;

            @SerializedName("fxRate")
            private Number fxRate;

            @SerializedName("instrumentId")
            private String instrumentId;

            @SerializedName("instrumentName")
            private String instrumentName;

            @SerializedName("isin")
            private String isin;

            @SerializedName("side")
            private String mSide;

            @SerializedName("type")
            private String mType;

            @SerializedName("price")
            private BigDecimal price;

            @SerializedName("priceUnit")
            private PriceUnit priceUnit;

            @SerializedName("quantity")
            private BigDecimal quantity;

            @SerializedName("reason")
            private ReasonType reason;

            @SerializedName("subReason")
            private SubReasonType subReason;

            @SerializedName("valueDate")
            private String valueDate;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Activities$Entry$Metadata$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_;
                    _childSerializers$_anonymous_ = Activities.Entry.Metadata._childSerializers$_anonymous_();
                    return _childSerializers$_anonymous_;
                }
            }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Activities$Entry$Metadata$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_$0;
                    _childSerializers$_anonymous_$0 = Activities.Entry.Metadata._childSerializers$_anonymous_$0();
                    return _childSerializers$_anonymous_$0;
                }
            }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Activities$Entry$Metadata$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_$1;
                    _childSerializers$_anonymous_$1 = Activities.Entry.Metadata._childSerializers$_anonymous_$1();
                    return _childSerializers$_anonymous_$1;
                }
            }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Activities$Entry$Metadata$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_$2;
                    _childSerializers$_anonymous_$2 = Activities.Entry.Metadata._childSerializers$_anonymous_$2();
                    return _childSerializers$_anonymous_$2;
                }
            }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Activities$Entry$Metadata$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_$3;
                    _childSerializers$_anonymous_$3 = Activities.Entry.Metadata._childSerializers$_anonymous_$3();
                    return _childSerializers$_anonymous_$3;
                }
            }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Activities$Entry$Metadata$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_$4;
                    _childSerializers$_anonymous_$4 = Activities.Entry.Metadata._childSerializers$_anonymous_$4();
                    return _childSerializers$_anonymous_$4;
                }
            }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Activities$Entry$Metadata$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_$5;
                    _childSerializers$_anonymous_$5 = Activities.Entry.Metadata._childSerializers$_anonymous_$5();
                    return _childSerializers$_anonymous_$5;
                }
            })};

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
                return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
                return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
                return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
                return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
                return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.Activities.Entry.Metadata.PriceUnit", PriceUnit.values(), new String[]{LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "percentage"}, new Annotation[][]{null, null}, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
                return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.Activities.Entry.Metadata.ReasonType", ReasonType.values(), new String[]{"market-order", "corporate-action", "asset-transfer", Request.JsonKeys.OTHER}, new Annotation[][]{null, null, null, null}, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
                return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.Activities.Entry.Metadata.SubReasonType", SubReasonType.values(), new String[]{"maturity", "partial-maturity", "early-maturity", "stock-split", "reverse-stock-split", "merger", "capital-increase", "delisting", "repurchase-offer", "tender-offer", "bonus-issue"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null}, null);
            }

            @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
            public static /* synthetic */ void getAmount$annotations() {
            }

            @SerialName("currency")
            public static /* synthetic */ void getCurrency$annotations() {
            }

            @SerialName(StringLookupFactory.KEY_DATE)
            public static /* synthetic */ void getDate$annotations() {
            }

            @SerialName("fxRate")
            public static /* synthetic */ void getFxRate$annotations() {
            }

            @SerialName("instrumentId")
            public static /* synthetic */ void getInstrumentId$annotations() {
            }

            @SerialName("instrumentName")
            public static /* synthetic */ void getInstrumentName$annotations() {
            }

            @SerialName("isin")
            public static /* synthetic */ void getIsin$annotations() {
            }

            @SerialName("side")
            public static /* synthetic */ void getMSide$annotations() {
            }

            @SerialName("type")
            public static /* synthetic */ void getMType$annotations() {
            }

            @SerialName("price")
            public static /* synthetic */ void getPrice$annotations() {
            }

            @SerialName("priceUnit")
            public static /* synthetic */ void getPriceUnit$annotations() {
            }

            @SerialName("quantity")
            public static /* synthetic */ void getQuantity$annotations() {
            }

            @SerialName("reason")
            public static /* synthetic */ void getReason$annotations() {
            }

            @SerialName("subReason")
            public static /* synthetic */ void getSubReason$annotations() {
            }

            @SerialName("valueDate")
            public static /* synthetic */ void getValueDate$annotations() {
            }

            /* compiled from: Activities.kt */
            @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<Metadata> serializer() {
                    return Activities$Entry$Metadata$$serializer.INSTANCE;
                }
            }

            public Metadata() {
            }

            public /* synthetic */ Metadata(int i, BigDecimal bigDecimal, String str, String str2, Number number, String str3, String str4, String str5, BigDecimal bigDecimal2, BigDecimal bigDecimal3, String str6, String str7, String str8, PriceUnit priceUnit, ReasonType reasonType, SubReasonType subReasonType, SerializationConstructorMarker serializationConstructorMarker) {
                if ((i & 1) == 0) {
                    this.amount = null;
                } else {
                    this.amount = bigDecimal;
                }
                if ((i & 2) == 0) {
                    this.currency = null;
                } else {
                    this.currency = str;
                }
                if ((i & 4) == 0) {
                    this.date = null;
                } else {
                    this.date = str2;
                }
                if ((i & 8) == 0) {
                    this.fxRate = null;
                } else {
                    this.fxRate = number;
                }
                if ((i & 16) == 0) {
                    this.instrumentName = null;
                } else {
                    this.instrumentName = str3;
                }
                if ((i & 32) == 0) {
                    this.instrumentId = null;
                } else {
                    this.instrumentId = str4;
                }
                if ((i & 64) == 0) {
                    this.isin = null;
                } else {
                    this.isin = str5;
                }
                if ((i & 128) == 0) {
                    this.price = null;
                } else {
                    this.price = bigDecimal2;
                }
                if ((i & 256) == 0) {
                    this.quantity = null;
                } else {
                    this.quantity = bigDecimal3;
                }
                if ((i & 512) == 0) {
                    this.mType = null;
                } else {
                    this.mType = str6;
                }
                if ((i & 1024) == 0) {
                    this.mSide = null;
                } else {
                    this.mSide = str7;
                }
                if ((i & 2048) == 0) {
                    this.valueDate = null;
                } else {
                    this.valueDate = str8;
                }
                if ((i & 4096) == 0) {
                    this.priceUnit = null;
                } else {
                    this.priceUnit = priceUnit;
                }
                if ((i & 8192) == 0) {
                    this.reason = null;
                } else {
                    this.reason = reasonType;
                }
                if ((i & 16384) == 0) {
                    this.subReason = null;
                } else {
                    this.subReason = subReasonType;
                }
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$data_playStoreRelease(Metadata self, CompositeEncoder output, SerialDescriptor serialDesc) {
                Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
                if (output.shouldEncodeElementDefault(serialDesc, 0) || self.amount != null) {
                    output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.amount);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 1) || self.currency != null) {
                    output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.currency);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 2) || self.date != null) {
                    output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.date);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 3) || self.fxRate != null) {
                    output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.fxRate);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 4) || self.instrumentName != null) {
                    output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.instrumentName);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 5) || self.instrumentId != null) {
                    output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.instrumentId);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 6) || self.isin != null) {
                    output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.isin);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 7) || self.price != null) {
                    output.encodeNullableSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.price);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 8) || self.quantity != null) {
                    output.encodeNullableSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.quantity);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 9) || self.mType != null) {
                    output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.mType);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 10) || self.mSide != null) {
                    output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.mSide);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 11) || self.valueDate != null) {
                    output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.valueDate);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 12) || self.priceUnit != null) {
                    output.encodeNullableSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.priceUnit);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 13) || self.reason != null) {
                    output.encodeNullableSerializableElement(serialDesc, 13, lazyArr[13].getValue(), self.reason);
                }
                if (!output.shouldEncodeElementDefault(serialDesc, 14) && self.subReason == null) {
                    return;
                }
                output.encodeNullableSerializableElement(serialDesc, 14, lazyArr[14].getValue(), self.subReason);
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: Activities.kt */
            @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b4\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7¨\u00068"}, d2 = {"Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$Type;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "AdvisoryFee", "BeStockExchangeTax012", "BeStockExchangeTax035", "BeStockExchangeTax132", "BondAccruedInterest", "BondCoupon", "BonusPayment", "CapitalGainTax", "CapitalGainTaxRefund", "CorporateActionsCompensation", "CorporateActionsFractions", "CurrencyConversionFee", "CustodyFee", "Deposit", "Disinvestment", "Dividend", "DividendTax", "DividendTaxRefund", "EsFinancialTransactionTax", "Fee", "FeeRefund", "FrFinancialTransactionTax", "GBPTMLevy", "GBStampDuty", "GiroIn", "GiroOut", "GlobalCustodyFee", "HKStampDuty", "IEIrishPTML", "IEStampDuty", "Investment", "ItFinancialTransactionTax", "Maturity", "MyStampDuty", "StampDutyTax", "StampDutyTaxRefund", "TradingFee", "UpFrontFee", "WealthPlatformFee", "Withdrawal", "WithholdingTaxAccruedInterestCredit", "WithholdingTaxAccruedInterestDebit", "WithholdingTaxCouponCredit", "WithholdingTaxCouponDebit", "WithholdingTaxIssueDiscountCredit", "WithholdingTaxIssueDiscountDebit", "ZASecurityTransferTax", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Type implements KeyEnum {
                private static final /* synthetic */ EnumEntries $ENTRIES;
                private static final /* synthetic */ Type[] $VALUES;
                public static final Type AdvisoryFee = new Type("AdvisoryFee", 0, "advisory-fee");
                public static final Type BeStockExchangeTax012 = new Type("BeStockExchangeTax012", 1, "market-fee-be-stock-exchange-tax-012");
                public static final Type BeStockExchangeTax035 = new Type("BeStockExchangeTax035", 2, "market-fee-be-stock-exchange-tax-035");
                public static final Type BeStockExchangeTax132 = new Type("BeStockExchangeTax132", 3, "market-fee-be-stock-exchange-tax-132");
                public static final Type BondAccruedInterest = new Type("BondAccruedInterest", 4, "bond-accrued-interest");
                public static final Type BondCoupon = new Type("BondCoupon", 5, "bond-coupon");
                public static final Type BonusPayment = new Type("BonusPayment", 6, "bonus-payment");
                public static final Type CapitalGainTax = new Type("CapitalGainTax", 7, "capital-gain-tax");
                public static final Type CapitalGainTaxRefund = new Type("CapitalGainTaxRefund", 8, "capital-gain-tax-refund");
                public static final Type CorporateActionsCompensation = new Type("CorporateActionsCompensation", 9, "corporate-actions-compensation");
                public static final Type CorporateActionsFractions = new Type("CorporateActionsFractions", 10, "corporate-actions-fractions");
                public static final Type CurrencyConversionFee = new Type("CurrencyConversionFee", 11, "currency-conversion-fee");
                public static final Type CustodyFee = new Type("CustodyFee", 12, "custody-fee");
                public static final Type Deposit = new Type("Deposit", 13, "deposit");
                public static final Type Disinvestment = new Type("Disinvestment", 14, "disinvestment");
                public static final Type Dividend = new Type("Dividend", 15, "dividend");
                public static final Type DividendTax = new Type("DividendTax", 16, "dividend-tax");
                public static final Type DividendTaxRefund = new Type("DividendTaxRefund", 17, "dividend-tax-refund");
                public static final Type EsFinancialTransactionTax = new Type("EsFinancialTransactionTax", 18, "market-fee-es-financial-transaction-tax");
                public static final Type Fee = new Type("Fee", 19, "fee");
                public static final Type FeeRefund = new Type("FeeRefund", 20, "fee-refund");
                public static final Type FrFinancialTransactionTax = new Type("FrFinancialTransactionTax", 21, "market-fee-fr-financial-transaction-tax");
                public static final Type GBPTMLevy = new Type("GBPTMLevy", 22, "market-fee-gb-panel-of-takeovers-and-mergers-levy");
                public static final Type GBStampDuty = new Type("GBStampDuty", 23, "market-fee-gb-stamp-duty");
                public static final Type GiroIn = new Type("GiroIn", 24, "giro-in");
                public static final Type GiroOut = new Type("GiroOut", 25, "giro-out");
                public static final Type GlobalCustodyFee = new Type("GlobalCustodyFee", 26, "global-custody-fee");
                public static final Type HKStampDuty = new Type("HKStampDuty", 27, "market-fee-hk-stamp-duty");
                public static final Type IEIrishPTML = new Type("IEIrishPTML", 28, "market-fee-ie-irish-takeover-panel-levy");
                public static final Type IEStampDuty = new Type("IEStampDuty", 29, "market-fee-ie-stamp-duty");
                public static final Type Investment = new Type("Investment", 30, "investment");
                public static final Type ItFinancialTransactionTax = new Type("ItFinancialTransactionTax", 31, "market-fee-it-financial-transaction-tax");
                public static final Type Maturity = new Type("Maturity", 32, "maturity");
                public static final Type MyStampDuty = new Type("MyStampDuty", 33, "market-fee-my-stamp-duty");
                public static final Type StampDutyTax = new Type("StampDutyTax", 34, "stamp-duty-tax");
                public static final Type StampDutyTaxRefund = new Type("StampDutyTaxRefund", 35, "stamp-duty-tax-refund");
                public static final Type TradingFee = new Type("TradingFee", 36, "trading-fee");
                public static final Type UpFrontFee = new Type("UpFrontFee", 37, "upfront-fee");
                public static final Type WealthPlatformFee = new Type("WealthPlatformFee", 38, "wealth-platform-fee");
                public static final Type Withdrawal = new Type("Withdrawal", 39, "withdrawal");
                public static final Type WithholdingTaxAccruedInterestCredit = new Type("WithholdingTaxAccruedInterestCredit", 40, "withholding-tax-accrued-interest-credit");
                public static final Type WithholdingTaxAccruedInterestDebit = new Type("WithholdingTaxAccruedInterestDebit", 41, "withholding-tax-accrued-interest-debit");
                public static final Type WithholdingTaxCouponCredit = new Type("WithholdingTaxCouponCredit", 42, "withholding-tax-coupon-credit");
                public static final Type WithholdingTaxCouponDebit = new Type("WithholdingTaxCouponDebit", 43, "withholding-tax-coupon-debit");
                public static final Type WithholdingTaxIssueDiscountCredit = new Type("WithholdingTaxIssueDiscountCredit", 44, "withholding-tax-issue-discount-credit");
                public static final Type WithholdingTaxIssueDiscountDebit = new Type("WithholdingTaxIssueDiscountDebit", 45, "withholding-tax-issue-discount-debit");
                public static final Type ZASecurityTransferTax = new Type("ZASecurityTransferTax", 46, "market-fee-za-securities-transfer-tax");
                private final String key;

                private static final /* synthetic */ Type[] $values() {
                    return new Type[]{AdvisoryFee, BeStockExchangeTax012, BeStockExchangeTax035, BeStockExchangeTax132, BondAccruedInterest, BondCoupon, BonusPayment, CapitalGainTax, CapitalGainTaxRefund, CorporateActionsCompensation, CorporateActionsFractions, CurrencyConversionFee, CustodyFee, Deposit, Disinvestment, Dividend, DividendTax, DividendTaxRefund, EsFinancialTransactionTax, Fee, FeeRefund, FrFinancialTransactionTax, GBPTMLevy, GBStampDuty, GiroIn, GiroOut, GlobalCustodyFee, HKStampDuty, IEIrishPTML, IEStampDuty, Investment, ItFinancialTransactionTax, Maturity, MyStampDuty, StampDutyTax, StampDutyTaxRefund, TradingFee, UpFrontFee, WealthPlatformFee, Withdrawal, WithholdingTaxAccruedInterestCredit, WithholdingTaxAccruedInterestDebit, WithholdingTaxCouponCredit, WithholdingTaxCouponDebit, WithholdingTaxIssueDiscountCredit, WithholdingTaxIssueDiscountDebit, ZASecurityTransferTax};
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

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: Activities.kt */
            @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$Side;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Buy", "Sell", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Side implements KeyEnum {
                private static final /* synthetic */ EnumEntries $ENTRIES;
                private static final /* synthetic */ Side[] $VALUES;
                public static final Side Buy = new Side("Buy", 0, "buy");
                public static final Side Sell = new Side("Sell", 1, "sell");
                private final String key;

                private static final /* synthetic */ Side[] $values() {
                    return new Side[]{Buy, Sell};
                }

                public static EnumEntries<Side> getEntries() {
                    return $ENTRIES;
                }

                public static Side valueOf(String str) {
                    return (Side) Enum.valueOf(Side.class, str);
                }

                public static Side[] values() {
                    return (Side[]) $VALUES.clone();
                }

                private Side(String str, int i, String str2) {
                    this.key = str2;
                }

                @Override // com.moneyfarm.domain.KeyEnum
                public String getKey() {
                    return this.key;
                }

                static {
                    Side[] $values = $values();
                    $VALUES = $values;
                    $ENTRIES = EnumEntriesKt.enumEntries($values);
                }
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: Activities.kt */
            @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$PriceUnit;", "", "<init>", "(Ljava/lang/String;I)V", "Amount", "Percentage", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class PriceUnit {
                private static final /* synthetic */ EnumEntries $ENTRIES;
                private static final /* synthetic */ PriceUnit[] $VALUES;

                @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
                @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
                public static final PriceUnit Amount = new PriceUnit("Amount", 0);

                @SerializedName("percentage")
                @SerialName("percentage")
                public static final PriceUnit Percentage = new PriceUnit("Percentage", 1);

                private static final /* synthetic */ PriceUnit[] $values() {
                    return new PriceUnit[]{Amount, Percentage};
                }

                public static EnumEntries<PriceUnit> getEntries() {
                    return $ENTRIES;
                }

                public static PriceUnit valueOf(String str) {
                    return (PriceUnit) Enum.valueOf(PriceUnit.class, str);
                }

                public static PriceUnit[] values() {
                    return (PriceUnit[]) $VALUES.clone();
                }

                private PriceUnit(String str, int i) {
                }

                static {
                    PriceUnit[] $values = $values();
                    $VALUES = $values;
                    $ENTRIES = EnumEntriesKt.enumEntries($values);
                }
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: Activities.kt */
            @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$ReasonType;", "", "<init>", "(Ljava/lang/String;I)V", "MarketOrder", "CorporateAction", "AssetTransfer", "Other", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class ReasonType {
                private static final /* synthetic */ EnumEntries $ENTRIES;
                private static final /* synthetic */ ReasonType[] $VALUES;

                @SerializedName("market-order")
                @SerialName("market-order")
                public static final ReasonType MarketOrder = new ReasonType("MarketOrder", 0);

                @SerializedName("corporate-action")
                @SerialName("corporate-action")
                public static final ReasonType CorporateAction = new ReasonType("CorporateAction", 1);

                @SerializedName("asset-transfer")
                @SerialName("asset-transfer")
                public static final ReasonType AssetTransfer = new ReasonType("AssetTransfer", 2);

                @SerializedName(Request.JsonKeys.OTHER)
                @SerialName(Request.JsonKeys.OTHER)
                public static final ReasonType Other = new ReasonType("Other", 3);

                private static final /* synthetic */ ReasonType[] $values() {
                    return new ReasonType[]{MarketOrder, CorporateAction, AssetTransfer, Other};
                }

                public static EnumEntries<ReasonType> getEntries() {
                    return $ENTRIES;
                }

                public static ReasonType valueOf(String str) {
                    return (ReasonType) Enum.valueOf(ReasonType.class, str);
                }

                public static ReasonType[] values() {
                    return (ReasonType[]) $VALUES.clone();
                }

                private ReasonType(String str, int i) {
                }

                static {
                    ReasonType[] $values = $values();
                    $VALUES = $values;
                    $ENTRIES = EnumEntriesKt.enumEntries($values);
                }
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: Activities.kt */
            @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$SubReasonType;", "", "<init>", "(Ljava/lang/String;I)V", "Maturity", "PartialMaturity", "EarlyMaturity", "StockSplit", "ReverseStockSplit", "Merger", "CapitalIncrease", "Delisting", "RepurchaseOffer", "TenderOffer", "BonusIssue", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class SubReasonType {
                private static final /* synthetic */ EnumEntries $ENTRIES;
                private static final /* synthetic */ SubReasonType[] $VALUES;

                @SerializedName("maturity")
                @SerialName("maturity")
                public static final SubReasonType Maturity = new SubReasonType("Maturity", 0);

                @SerializedName("partial-maturity")
                @SerialName("partial-maturity")
                public static final SubReasonType PartialMaturity = new SubReasonType("PartialMaturity", 1);

                @SerializedName("early-maturity")
                @SerialName("early-maturity")
                public static final SubReasonType EarlyMaturity = new SubReasonType("EarlyMaturity", 2);

                @SerializedName("stock-split")
                @SerialName("stock-split")
                public static final SubReasonType StockSplit = new SubReasonType("StockSplit", 3);

                @SerializedName("reverse-stock-split")
                @SerialName("reverse-stock-split")
                public static final SubReasonType ReverseStockSplit = new SubReasonType("ReverseStockSplit", 4);

                @SerializedName("merger")
                @SerialName("merger")
                public static final SubReasonType Merger = new SubReasonType("Merger", 5);

                @SerializedName("capital-increase")
                @SerialName("capital-increase")
                public static final SubReasonType CapitalIncrease = new SubReasonType("CapitalIncrease", 6);

                @SerializedName("delisting")
                @SerialName("delisting")
                public static final SubReasonType Delisting = new SubReasonType("Delisting", 7);

                @SerializedName("repurchase-offer")
                @SerialName("repurchase-offer")
                public static final SubReasonType RepurchaseOffer = new SubReasonType("RepurchaseOffer", 8);

                @SerializedName("tender-offer")
                @SerialName("tender-offer")
                public static final SubReasonType TenderOffer = new SubReasonType("TenderOffer", 9);

                @SerializedName("bonus-issue")
                @SerialName("bonus-issue")
                public static final SubReasonType BonusIssue = new SubReasonType("BonusIssue", 10);

                private static final /* synthetic */ SubReasonType[] $values() {
                    return new SubReasonType[]{Maturity, PartialMaturity, EarlyMaturity, StockSplit, ReverseStockSplit, Merger, CapitalIncrease, Delisting, RepurchaseOffer, TenderOffer, BonusIssue};
                }

                public static EnumEntries<SubReasonType> getEntries() {
                    return $ENTRIES;
                }

                public static SubReasonType valueOf(String str) {
                    return (SubReasonType) Enum.valueOf(SubReasonType.class, str);
                }

                public static SubReasonType[] values() {
                    return (SubReasonType[]) $VALUES.clone();
                }

                private SubReasonType(String str, int i) {
                }

                static {
                    SubReasonType[] $values = $values();
                    $VALUES = $values;
                    $ENTRIES = EnumEntriesKt.enumEntries($values);
                }
            }

            public final BigDecimal getAmount() {
                return this.amount;
            }

            public final void setAmount(BigDecimal bigDecimal) {
                this.amount = bigDecimal;
            }

            public final String getCurrency() {
                return this.currency;
            }

            public final void setCurrency(String str) {
                this.currency = str;
            }

            public final String getDate() {
                return this.date;
            }

            public final void setDate(String str) {
                this.date = str;
            }

            public final Number getFxRate() {
                return this.fxRate;
            }

            public final void setFxRate(Number number) {
                this.fxRate = number;
            }

            public final String getInstrumentName() {
                return this.instrumentName;
            }

            public final void setInstrumentName(String str) {
                this.instrumentName = str;
            }

            public final String getInstrumentId() {
                return this.instrumentId;
            }

            public final void setInstrumentId(String str) {
                this.instrumentId = str;
            }

            public final String getIsin() {
                return this.isin;
            }

            public final void setIsin(String str) {
                this.isin = str;
            }

            public final BigDecimal getPrice() {
                return this.price;
            }

            public final void setPrice(BigDecimal bigDecimal) {
                this.price = bigDecimal;
            }

            public final BigDecimal getQuantity() {
                return this.quantity;
            }

            public final void setQuantity(BigDecimal bigDecimal) {
                this.quantity = bigDecimal;
            }

            public final String getMType() {
                return this.mType;
            }

            public final void setMType(String str) {
                this.mType = str;
            }

            public final Type getType() {
                Type type;
                String str = this.mType;
                Type[] values = Type.values();
                int length = values.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        type = null;
                        break;
                    }
                    type = values[i];
                    Type type2 = type;
                    if (str != null && StringsKt.equals(str, type2.getKey(), true)) {
                        break;
                    }
                    i++;
                }
                return type;
            }

            public final String getMSide() {
                return this.mSide;
            }

            public final void setMSide(String str) {
                this.mSide = str;
            }

            public final Side getSide() {
                Side side;
                String str = this.mSide;
                Side[] values = Side.values();
                int length = values.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        side = null;
                        break;
                    }
                    side = values[i];
                    Side side2 = side;
                    if (str != null && StringsKt.equals(str, side2.getKey(), true)) {
                        break;
                    }
                    i++;
                }
                return side;
            }

            public final String getValueDate() {
                return this.valueDate;
            }

            public final void setValueDate(String str) {
                this.valueDate = str;
            }

            public final PriceUnit getPriceUnit() {
                return this.priceUnit;
            }

            public final void setPriceUnit(PriceUnit priceUnit) {
                this.priceUnit = priceUnit;
            }

            public final ReasonType getReason() {
                return this.reason;
            }

            public final void setReason(ReasonType reasonType) {
                this.reason = reasonType;
            }

            public final SubReasonType getSubReason() {
                return this.subReason;
            }

            public final void setSubReason(SubReasonType subReasonType) {
                this.subReason = subReasonType;
            }
        }

        public final Type getType() {
            Type type;
            String str = this.mType;
            Type[] values = Type.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    type = null;
                    break;
                }
                type = values[i];
                Type type2 = type;
                if (str != null && StringsKt.equals(str, type2.getKey(), true)) {
                    break;
                }
                i++;
            }
            return type;
        }
    }
}
