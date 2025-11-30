package com.moneyfarm.showcase;

import android.content.res.AssetManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.data.legacy.WizardGroup;
import com.moneyfarm.data.legacy.WizardStep;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.VMGroup;
import com.moneyfarm.showcase.WizardShowcaseViewModel;
import io.sentry.protocol.Request;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: WizardShowcaseViewModel.kt */
@Metadata(d1 = {"\u0000u\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001$\b\u0007\u0018\u0000 92\u00020\u0001:\u00059:;<=B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0002J\u0016\u0010,\u001a\u00020-2\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eJ\u0010\u0010/\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u000101J\u000e\u00102\u001a\u00020-2\u0006\u00103\u001a\u000204J\u0016\u00105\u001a\u00020-2\u0006\u00103\u001a\u0002042\u0006\u00106\u001a\u00020!J\u0006\u00107\u001a\u00020-J\b\u00108\u001a\u00020-H\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000e0\u00118F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u000e0\u00118F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0013R\u001a\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u000e0\u00118F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0013R\u0010\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%R\u001b\u0010&\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b(\u0010)¨\u0006>"}, d2 = {"Lcom/moneyfarm/showcase/WizardShowcaseViewModel;", "Lcom/moneyfarm/MfViewModel;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "wizardManager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "getUserDataSource", "()Lcom/moneyfarm/domain/datasource/UserDataSource;", "getWizardManager", "()Lcom/moneyfarm/sections/wizard/WizardManager;", "mRealtimeStepsLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/moneyfarm/data/legacy/WizardStep;", "realtimeStepsLiveData", "Landroidx/lifecycle/LiveData;", "getRealtimeStepsLiveData", "()Landroidx/lifecycle/LiveData;", "mSupportedComponentGroupLiveData", "Lcom/moneyfarm/sections/wizard/viewmodels/VMGroup;", "supportedComponentGroupLiveData", "getSupportedComponentGroupLiveData", "mShowcaseItemsLiveData", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItem;", "showcaseItemsLiveData", "getShowcaseItemsLiveData", "mShowcaseComponentsLiveData", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseComponent;", "showcaseComponentsLiveData", "getShowcaseComponentsLiveData", "configPath", "", "key", "mFirebaseChangeListener", "com/moneyfarm/showcase/WizardShowcaseViewModel$mFirebaseChangeListener$1", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel$mFirebaseChangeListener$1;", "databaseReference", "Lcom/google/firebase/database/DatabaseReference;", "getDatabaseReference", "()Lcom/google/firebase/database/DatabaseReference;", "databaseReference$delegate", "Lkotlin/Lazy;", "initializeSteps", "", "steps", "initializeGroup", "wizardGroup", "Lcom/moneyfarm/data/legacy/WizardGroup;", "getShowcaseComponentsList", "assetManager", "Landroid/content/res/AssetManager;", "getShowcaseComponentVariants", "componentKey", "attachFirebaseListener", "onCleared", "Companion", "ShowcaseComponent", "ShowcaseItem", "ShowcaseRealtimeItem", "ShowcaseItemType", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class WizardShowcaseViewModel extends MfViewModel {
    private static final String LOW_KNOWLEDGE_KEY = "LOW_KNOWLEDGE_KEY";
    private static final String REALTIME_KEY = "aaa-firebase-realtime";
    private static final String REALTIME_TITLE = "Firebase realtime";

    /* renamed from: databaseReference$delegate, reason: from kotlin metadata */
    private final Lazy databaseReference;
    private final WizardShowcaseViewModel$mFirebaseChangeListener$1 mFirebaseChangeListener;
    private final MutableLiveData<List<WizardStep>> mRealtimeStepsLiveData;
    private final MutableLiveData<List<ShowcaseComponent>> mShowcaseComponentsLiveData;
    private final MutableLiveData<List<ShowcaseItem>> mShowcaseItemsLiveData;
    private final MutableLiveData<List<VMGroup>> mSupportedComponentGroupLiveData;
    private final UserDataSource userDataSource;
    private final WizardManager wizardManager;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String LOW_KNOWLEDGE_TITLE = "LowKnowledge Page";
    private static final ShowcaseItem lowKnowledgeShowcaseItem = new ShowcaseItem(ShowcaseItemType.INJECT_STATIC_JSON, LOW_KNOWLEDGE_TITLE, "", null, null, 16, null);

    /* JADX WARN: Type inference failed for: r2v5, types: [com.moneyfarm.showcase.WizardShowcaseViewModel$mFirebaseChangeListener$1] */
    public WizardShowcaseViewModel(UserDataSource userDataSource, WizardManager wizardManager) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(wizardManager, "wizardManager");
        this.userDataSource = userDataSource;
        this.wizardManager = wizardManager;
        this.mRealtimeStepsLiveData = new MutableLiveData<>();
        this.mSupportedComponentGroupLiveData = new MutableLiveData<>();
        this.mShowcaseItemsLiveData = new MutableLiveData<>();
        this.mShowcaseComponentsLiveData = new MutableLiveData<>();
        this.mFirebaseChangeListener = new ValueEventListener() { // from class: com.moneyfarm.showcase.WizardShowcaseViewModel$mFirebaseChangeListener$1
            @Override // com.google.firebase.database.ValueEventListener
            public void onCancelled(DatabaseError p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // com.google.firebase.database.ValueEventListener
            public void onDataChange(DataSnapshot dataSnapshot) {
                String str;
                Object m22924constructorimpl;
                Object m22924constructorimpl2;
                Intrinsics.checkNotNullParameter(dataSnapshot, "dataSnapshot");
                SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
                Object value = dataSnapshot.getValue();
                if (value == null || (str = Reflection.getOrCreateKotlinClass(value.getClass()).getSimpleName()) == null) {
                    str = AbstractJsonLexerKt.NULL;
                }
                String str2 = str;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Json kotlinxJson = serializationUtils.getKotlinxJson();
                    m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson.encodeToString(BuiltinSerializersKt.getNullable(SerializersKt.noCompiledSerializer(kotlinxJson.getSerializersModule(), Reflection.getOrCreateKotlinClass(Object.class))), value));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
                }
                Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
                if (m22927exceptionOrNullimpl != null) {
                    String json = SerializationUtils.INSTANCE.getGson().toJson(value);
                    SerializationLoggingUtils.log$default(SerializationLoggingUtils.INSTANCE, SerializationLoggingUtils.Operation.Serialization, str2, m22927exceptionOrNullimpl, null, json, null, 40, null);
                    Intrinsics.checkNotNullExpressionValue(json, "also(...)");
                    m22924constructorimpl = json;
                }
                String str3 = (String) m22924constructorimpl;
                SerializationUtils serializationUtils2 = SerializationUtils.INSTANCE;
                Type type = new TypeToken<List<? extends WizardStep>>() { // from class: com.moneyfarm.showcase.WizardShowcaseViewModel$mFirebaseChangeListener$1$onDataChange$$inlined$deserializeWithFallback$1
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    Json kotlinxJson2 = serializationUtils2.getKotlinxJson();
                    kotlinxJson2.getSerializersModule();
                    m22924constructorimpl2 = Result.m22924constructorimpl(kotlinxJson2.decodeFromString(new ArrayListSerializer(WizardStep.INSTANCE.serializer()), str3));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    m22924constructorimpl2 = Result.m22924constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable m22927exceptionOrNullimpl2 = Result.m22927exceptionOrNullimpl(m22924constructorimpl2);
                if (m22927exceptionOrNullimpl2 != null) {
                    Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(str3, type);
                    SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
                    SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
                    String simpleName = Reflection.getOrCreateKotlinClass(List.class).getSimpleName();
                    if (simpleName == null) {
                        simpleName = "Unknown";
                    }
                    SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName, m22927exceptionOrNullimpl2, null, fromJson, null, 40, null);
                    m22924constructorimpl2 = fromJson;
                }
                WizardShowcaseViewModel.this.initializeSteps((List) m22924constructorimpl2);
            }
        };
        this.databaseReference = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.showcase.WizardShowcaseViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                DatabaseReference databaseReference_delegate$lambda$0;
                databaseReference_delegate$lambda$0 = WizardShowcaseViewModel.databaseReference_delegate$lambda$0();
                return databaseReference_delegate$lambda$0;
            }
        });
    }

    public final UserDataSource getUserDataSource() {
        return this.userDataSource;
    }

    public final WizardManager getWizardManager() {
        return this.wizardManager;
    }

    /* compiled from: WizardShowcaseViewModel.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/showcase/WizardShowcaseViewModel$Companion;", "", "<init>", "()V", WizardShowcaseViewModel.LOW_KNOWLEDGE_KEY, "", "LOW_KNOWLEDGE_TITLE", "REALTIME_KEY", "REALTIME_TITLE", "lowKnowledgeShowcaseItem", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItem;", "getLowKnowledgeShowcaseItem", "()Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItem;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ShowcaseItem getLowKnowledgeShowcaseItem() {
            return WizardShowcaseViewModel.lowKnowledgeShowcaseItem;
        }
    }

    public final LiveData<List<WizardStep>> getRealtimeStepsLiveData() {
        return this.mRealtimeStepsLiveData;
    }

    public final LiveData<List<VMGroup>> getSupportedComponentGroupLiveData() {
        return this.mSupportedComponentGroupLiveData;
    }

    public final LiveData<List<ShowcaseItem>> getShowcaseItemsLiveData() {
        return this.mShowcaseItemsLiveData;
    }

    public final LiveData<List<ShowcaseComponent>> getShowcaseComponentsLiveData() {
        return this.mShowcaseComponentsLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String configPath(String key) {
        return "wizardShowcase/" + key + ".json";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DatabaseReference databaseReference_delegate$lambda$0() {
        DatabaseReference reference = FirebaseDatabase.getInstance().getReference("wizardShowcase/steps");
        Intrinsics.checkNotNullExpressionValue(reference, "getReference(...)");
        return reference;
    }

    private final DatabaseReference getDatabaseReference() {
        return (DatabaseReference) this.databaseReference.getValue();
    }

    public final void initializeSteps(List<WizardStep> steps) {
        if (steps != null) {
            this.mRealtimeStepsLiveData.setValue(steps);
        }
    }

    public final void initializeGroup(WizardGroup wizardGroup) {
        if (wizardGroup == null) {
            return;
        }
        this.mSupportedComponentGroupLiveData.setValue(VMGroup.INSTANCE.wrap("wizard_showcase.showcaseStepId", new VMComponent.WizardFlowInfo("id", "flow-id", "showcaseStepId"), CollectionsKt.listOf(wizardGroup), this.wizardManager));
    }

    public final void getShowcaseComponentsList(AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new WizardShowcaseViewModel$getShowcaseComponentsList$1(this, assetManager, null), 3, null);
    }

    public final void getShowcaseComponentVariants(AssetManager assetManager, String componentKey) {
        Object m22924constructorimpl;
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(componentKey, "componentKey");
        try {
            SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
            InputStream open = assetManager.open(configPath(componentKey));
            Intrinsics.checkNotNullExpressionValue(open, "open(...)");
            Reader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                String readText = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                Type type = new TypeToken<List<? extends ShowcaseItem>>() { // from class: com.moneyfarm.showcase.WizardShowcaseViewModel$getShowcaseComponentVariants$$inlined$deserializeStreamWithFallback$default$1
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Json kotlinxJson = serializationUtils.getKotlinxJson();
                    m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson.decodeFromString(new ArrayListSerializer(SerializersKt.noCompiledSerializer(kotlinxJson.getSerializersModule(), Reflection.getOrCreateKotlinClass(ShowcaseItem.class))), readText));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
                }
                Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
                if (m22927exceptionOrNullimpl != null) {
                    Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(readText, type);
                    SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
                    SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
                    String simpleName = Reflection.getOrCreateKotlinClass(List.class).getSimpleName();
                    if (simpleName == null) {
                        simpleName = "Unknown";
                    }
                    SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName, m22927exceptionOrNullimpl, null, fromJson, null, 40, null);
                    m22924constructorimpl = fromJson;
                }
                this.mShowcaseItemsLiveData.setValue((List) m22924constructorimpl);
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    public final void attachFirebaseListener() {
        getDatabaseReference().addValueEventListener(this.mFirebaseChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        getDatabaseReference().removeEventListener(this.mFirebaseChangeListener);
    }

    /* compiled from: WizardShowcaseViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseComponent;", "", "isUserLogged", "", "key", "", "title", "items", "", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItem;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "()Z", "getKey", "()Ljava/lang/String;", "getTitle", "getItems", "()Ljava/util/List;", "authNeeded", "getAuthNeeded", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class ShowcaseComponent {
        public static final int $stable = 8;
        private final boolean isUserLogged;
        private final List<ShowcaseItem> items;
        private final String key;
        private final String title;

        /* compiled from: WizardShowcaseViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[WizardComponent.Type.values().length];
                try {
                    iArr[WizardComponent.Type.Citizenships.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WizardComponent.Type.ContractSignature.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[WizardComponent.Type.Fees.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[WizardComponent.Type.PhoneAppointment.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[WizardComponent.Type.PipCreationFeedback.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[WizardComponent.Type.PortfolioAmount.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[WizardComponent.Type.PortfolioOverview.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[WizardComponent.Type.PortfolioRecommendationPreview.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[WizardComponent.Type.TaxCountry.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[WizardComponent.Type.Upload.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ShowcaseComponent copy$default(ShowcaseComponent showcaseComponent, boolean z, String str, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = showcaseComponent.isUserLogged;
            }
            if ((i & 2) != 0) {
                str = showcaseComponent.key;
            }
            if ((i & 4) != 0) {
                str2 = showcaseComponent.title;
            }
            if ((i & 8) != 0) {
                list = showcaseComponent.items;
            }
            return showcaseComponent.copy(z, str, str2, list);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsUserLogged() {
            return this.isUserLogged;
        }

        /* renamed from: component2, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final List<ShowcaseItem> component4() {
            return this.items;
        }

        public final ShowcaseComponent copy(boolean isUserLogged, String key, String title, List<ShowcaseItem> items) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(items, "items");
            return new ShowcaseComponent(isUserLogged, key, title, items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowcaseComponent)) {
                return false;
            }
            ShowcaseComponent showcaseComponent = (ShowcaseComponent) other;
            return this.isUserLogged == showcaseComponent.isUserLogged && Intrinsics.areEqual(this.key, showcaseComponent.key) && Intrinsics.areEqual(this.title, showcaseComponent.title) && Intrinsics.areEqual(this.items, showcaseComponent.items);
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.isUserLogged) * 31) + this.key.hashCode()) * 31) + this.title.hashCode()) * 31) + this.items.hashCode();
        }

        public String toString() {
            return "ShowcaseComponent(isUserLogged=" + this.isUserLogged + ", key=" + this.key + ", title=" + this.title + ", items=" + this.items + ")";
        }

        public ShowcaseComponent(boolean z, String key, String title, List<ShowcaseItem> items) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(items, "items");
            this.isUserLogged = z;
            this.key = key;
            this.title = title;
            this.items = items;
        }

        public final List<ShowcaseItem> getItems() {
            return this.items;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTitle() {
            return this.title;
        }

        public final boolean isUserLogged() {
            return this.isUserLogged;
        }

        public final boolean getAuthNeeded() {
            WizardComponent.Type type;
            boolean z;
            if (!this.isUserLogged) {
                String str = this.key;
                WizardComponent.Type[] values = WizardComponent.Type.values();
                int length = values.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        type = null;
                        break;
                    }
                    type = values[i];
                    WizardComponent.Type type2 = type;
                    if (str != null && StringsKt.equals(str, type2.getKey(), true)) {
                        break;
                    }
                    i++;
                }
                WizardComponent.Type type3 = type;
                switch (type3 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type3.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        z = true;
                        break;
                    default:
                        z = Intrinsics.areEqual(this.key, WizardShowcaseViewModel.REALTIME_KEY);
                        break;
                }
                if (z) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: WizardShowcaseViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015JD\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItem;", "", "type", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItemType;", "title", "", "subtitle", "group", "Lcom/moneyfarm/data/legacy/WizardGroup;", "singleComponentMode", "", "<init>", "(Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItemType;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/legacy/WizardGroup;Ljava/lang/Boolean;)V", "getType", "()Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItemType;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getGroup", "()Lcom/moneyfarm/data/legacy/WizardGroup;", "getSingleComponentMode", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItemType;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/legacy/WizardGroup;Ljava/lang/Boolean;)Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItem;", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class ShowcaseItem {
        public static final int $stable = 8;
        private final WizardGroup group;
        private final Boolean singleComponentMode;
        private final String subtitle;
        private final String title;
        private final ShowcaseItemType type;

        public static /* synthetic */ ShowcaseItem copy$default(ShowcaseItem showcaseItem, ShowcaseItemType showcaseItemType, String str, String str2, WizardGroup wizardGroup, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                showcaseItemType = showcaseItem.type;
            }
            if ((i & 2) != 0) {
                str = showcaseItem.title;
            }
            if ((i & 4) != 0) {
                str2 = showcaseItem.subtitle;
            }
            if ((i & 8) != 0) {
                wizardGroup = showcaseItem.group;
            }
            if ((i & 16) != 0) {
                bool = showcaseItem.singleComponentMode;
            }
            Boolean bool2 = bool;
            String str3 = str2;
            return showcaseItem.copy(showcaseItemType, str, str3, wizardGroup, bool2);
        }

        /* renamed from: component1, reason: from getter */
        public final ShowcaseItemType getType() {
            return this.type;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component3, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: component4, reason: from getter */
        public final WizardGroup getGroup() {
            return this.group;
        }

        /* renamed from: component5, reason: from getter */
        public final Boolean getSingleComponentMode() {
            return this.singleComponentMode;
        }

        public final ShowcaseItem copy(ShowcaseItemType type, String title, String subtitle, WizardGroup group, Boolean singleComponentMode) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            return new ShowcaseItem(type, title, subtitle, group, singleComponentMode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowcaseItem)) {
                return false;
            }
            ShowcaseItem showcaseItem = (ShowcaseItem) other;
            return this.type == showcaseItem.type && Intrinsics.areEqual(this.title, showcaseItem.title) && Intrinsics.areEqual(this.subtitle, showcaseItem.subtitle) && Intrinsics.areEqual(this.group, showcaseItem.group) && Intrinsics.areEqual(this.singleComponentMode, showcaseItem.singleComponentMode);
        }

        public int hashCode() {
            int hashCode = ((((this.type.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31;
            WizardGroup wizardGroup = this.group;
            int hashCode2 = (hashCode + (wizardGroup == null ? 0 : wizardGroup.hashCode())) * 31;
            Boolean bool = this.singleComponentMode;
            return hashCode2 + (bool != null ? bool.hashCode() : 0);
        }

        public String toString() {
            return "ShowcaseItem(type=" + this.type + ", title=" + this.title + ", subtitle=" + this.subtitle + ", group=" + this.group + ", singleComponentMode=" + this.singleComponentMode + ")";
        }

        public ShowcaseItem(ShowcaseItemType type, String title, String subtitle, WizardGroup wizardGroup, Boolean bool) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            this.type = type;
            this.title = title;
            this.subtitle = subtitle;
            this.group = wizardGroup;
            this.singleComponentMode = bool;
        }

        public /* synthetic */ ShowcaseItem(ShowcaseItemType showcaseItemType, String str, String str2, WizardGroup wizardGroup, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(showcaseItemType, str, str2, wizardGroup, (i & 16) != 0 ? false : bool);
        }

        public final WizardGroup getGroup() {
            return this.group;
        }

        public final Boolean getSingleComponentMode() {
            return this.singleComponentMode;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public final ShowcaseItemType getType() {
            return this.type;
        }
    }

    /* compiled from: WizardShowcaseViewModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseRealtimeItem;", "", "index", "", "title", "", "<init>", "(ILjava/lang/String;)V", "getIndex", "()I", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class ShowcaseRealtimeItem {
        public static final int $stable = 0;
        private final int index;
        private final String title;

        public static /* synthetic */ ShowcaseRealtimeItem copy$default(ShowcaseRealtimeItem showcaseRealtimeItem, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = showcaseRealtimeItem.index;
            }
            if ((i2 & 2) != 0) {
                str = showcaseRealtimeItem.title;
            }
            return showcaseRealtimeItem.copy(i, str);
        }

        /* renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final ShowcaseRealtimeItem copy(int index, String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new ShowcaseRealtimeItem(index, title);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowcaseRealtimeItem)) {
                return false;
            }
            ShowcaseRealtimeItem showcaseRealtimeItem = (ShowcaseRealtimeItem) other;
            return this.index == showcaseRealtimeItem.index && Intrinsics.areEqual(this.title, showcaseRealtimeItem.title);
        }

        public int hashCode() {
            return (Integer.hashCode(this.index) * 31) + this.title.hashCode();
        }

        public String toString() {
            return "ShowcaseRealtimeItem(index=" + this.index + ", title=" + this.title + ")";
        }

        public ShowcaseRealtimeItem(int i, String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.index = i;
            this.title = title;
        }

        public final int getIndex() {
            return this.index;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: WizardShowcaseViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItemType;", "", "<init>", "(Ljava/lang/String;I)V", "INJECT_STATIC_JSON", "INJECT_RUNTIME_JSON", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes11.dex */
    public static final class ShowcaseItemType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ShowcaseItemType[] $VALUES;
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;

        @SerializedName("STATIC")
        @SerialName("STATIC")
        public static final ShowcaseItemType INJECT_STATIC_JSON = new ShowcaseItemType("INJECT_STATIC_JSON", 0);

        @SerializedName("RUNTIME")
        @SerialName("RUNTIME")
        public static final ShowcaseItemType INJECT_RUNTIME_JSON = new ShowcaseItemType("INJECT_RUNTIME_JSON", 1);

        private static final /* synthetic */ ShowcaseItemType[] $values() {
            return new ShowcaseItemType[]{INJECT_STATIC_JSON, INJECT_RUNTIME_JSON};
        }

        public static EnumEntries<ShowcaseItemType> getEntries() {
            return $ENTRIES;
        }

        public static ShowcaseItemType valueOf(String str) {
            return (ShowcaseItemType) Enum.valueOf(ShowcaseItemType.class, str);
        }

        public static ShowcaseItemType[] values() {
            return (ShowcaseItemType[]) $VALUES.clone();
        }

        /* compiled from: WizardShowcaseViewModel.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItemType$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItemType;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) ShowcaseItemType.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<ShowcaseItemType> serializer() {
                return get$cachedSerializer();
            }
        }

        private ShowcaseItemType(String str, int i) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.showcase.WizardShowcaseViewModel.ShowcaseItemType", values(), new String[]{"STATIC", "RUNTIME"}, new Annotation[][]{null, null}, null);
        }

        static {
            ShowcaseItemType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
            INSTANCE = new Companion(null);
            $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.showcase.WizardShowcaseViewModel$ShowcaseItemType$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _init_$_anonymous_;
                    _init_$_anonymous_ = WizardShowcaseViewModel.ShowcaseItemType._init_$_anonymous_();
                    return _init_$_anonymous_;
                }
            });
        }
    }
}
