package com.moneyfarm.showcase;

import android.content.res.AssetManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.google.gson.reflect.TypeToken;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.showcase.WizardShowcaseViewModel;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WizardShowcaseViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.showcase.WizardShowcaseViewModel$getShowcaseComponentsList$1", f = "WizardShowcaseViewModel.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class WizardShowcaseViewModel$getShowcaseComponentsList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AssetManager $assetManager;
    int label;
    final /* synthetic */ WizardShowcaseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WizardShowcaseViewModel$getShowcaseComponentsList$1(WizardShowcaseViewModel wizardShowcaseViewModel, AssetManager assetManager, Continuation<? super WizardShowcaseViewModel$getShowcaseComponentsList$1> continuation) {
        super(2, continuation);
        this.this$0 = wizardShowcaseViewModel;
        this.$assetManager = assetManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WizardShowcaseViewModel$getShowcaseComponentsList$1(this.this$0, this.$assetManager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WizardShowcaseViewModel$getShowcaseComponentsList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object isUserLoggedIn;
        List emptyList;
        MutableLiveData mutableLiveData;
        List emptyList2;
        String configPath;
        BufferedReader bufferedReader;
        Object m22924constructorimpl;
        SerializationUtils serializationUtils;
        String configPath2;
        Object m22924constructorimpl2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            isUserLoggedIn = this.this$0.getUserDataSource().isUserLoggedIn(this);
            if (isUserLoggedIn == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            isUserLoggedIn = obj;
        }
        boolean booleanValue = ((Boolean) isUserLoggedIn).booleanValue();
        ArrayList arrayList = new ArrayList();
        AssetManager assetManager = this.$assetManager;
        WizardShowcaseViewModel wizardShowcaseViewModel = this.this$0;
        int i2 = 8192;
        try {
            serializationUtils = SerializationUtils.INSTANCE;
            configPath2 = wizardShowcaseViewModel.configPath("aaa-firebase-realtime");
            InputStream open = assetManager.open(configPath2);
            Intrinsics.checkNotNullExpressionValue(open, "open(...)");
            Reader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
            bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        } catch (IOException unused) {
            emptyList = CollectionsKt.emptyList();
        }
        try {
            String readText = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            Type type = new TypeToken<List<? extends WizardShowcaseViewModel.ShowcaseItem>>() { // from class: com.moneyfarm.showcase.WizardShowcaseViewModel$getShowcaseComponentsList$1$invokeSuspend$lambda$1$$inlined$deserializeStreamWithFallback$default$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            try {
                Result.Companion companion = Result.INSTANCE;
                Json kotlinxJson = serializationUtils.getKotlinxJson();
                m22924constructorimpl2 = Result.m22924constructorimpl(kotlinxJson.decodeFromString(new ArrayListSerializer(SerializersKt.noCompiledSerializer(kotlinxJson.getSerializersModule(), Reflection.getOrCreateKotlinClass(WizardShowcaseViewModel.ShowcaseItem.class))), readText));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m22924constructorimpl2 = Result.m22924constructorimpl(ResultKt.createFailure(th));
            }
            Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl2);
            if (m22927exceptionOrNullimpl != null) {
                Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(readText, type);
                SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
                SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
                String simpleName = Reflection.getOrCreateKotlinClass(List.class).getSimpleName();
                SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName == null ? "Unknown" : simpleName, m22927exceptionOrNullimpl, null, fromJson, null, 40, null);
                m22924constructorimpl2 = fromJson;
            }
            emptyList = (List) m22924constructorimpl2;
            arrayList.add(new WizardShowcaseViewModel.ShowcaseComponent(booleanValue, "aaa-firebase-realtime", "Firebase realtime", emptyList));
            arrayList.add(new WizardShowcaseViewModel.ShowcaseComponent(booleanValue, "LOW_KNOWLEDGE_KEY", "LowKnowledge Page", CollectionsKt.listOf(WizardShowcaseViewModel.INSTANCE.getLowKnowledgeShowcaseItem())));
            for (WizardComponent.Type type2 : WizardComponent.Type.getEntries()) {
                String key = type2.getKey();
                String name = type2.name();
                try {
                    SerializationUtils serializationUtils2 = SerializationUtils.INSTANCE;
                    configPath = wizardShowcaseViewModel.configPath(type2.getKey());
                    InputStream open2 = assetManager.open(configPath);
                    Intrinsics.checkNotNullExpressionValue(open2, "open(...)");
                    Reader inputStreamReader2 = new InputStreamReader(open2, Charsets.UTF_8);
                    bufferedReader = inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, i2);
                    try {
                        String readText2 = TextStreamsKt.readText(bufferedReader);
                        CloseableKt.closeFinally(bufferedReader, null);
                        Type type3 = new TypeToken<List<? extends WizardShowcaseViewModel.ShowcaseItem>>() { // from class: com.moneyfarm.showcase.WizardShowcaseViewModel$getShowcaseComponentsList$1$invokeSuspend$lambda$1$lambda$0$$inlined$deserializeStreamWithFallback$default$1
                        }.getType();
                        Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            Json kotlinxJson2 = serializationUtils2.getKotlinxJson();
                            m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson2.decodeFromString(new ArrayListSerializer(SerializersKt.noCompiledSerializer(kotlinxJson2.getSerializersModule(), Reflection.getOrCreateKotlinClass(WizardShowcaseViewModel.ShowcaseItem.class))), readText2));
                        } catch (Throwable th2) {
                            Result.Companion companion4 = Result.INSTANCE;
                            m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th2));
                        }
                        Throwable m22927exceptionOrNullimpl2 = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
                        if (m22927exceptionOrNullimpl2 != null) {
                            Object fromJson2 = SerializationUtils.INSTANCE.getGson().fromJson(readText2, type3);
                            SerializationLoggingUtils serializationLoggingUtils2 = SerializationLoggingUtils.INSTANCE;
                            SerializationLoggingUtils.Operation operation2 = SerializationLoggingUtils.Operation.Deserialization;
                            String simpleName2 = Reflection.getOrCreateKotlinClass(List.class).getSimpleName();
                            SerializationLoggingUtils.log$default(serializationLoggingUtils2, operation2, simpleName2 == null ? "Unknown" : simpleName2, m22927exceptionOrNullimpl2, null, fromJson2, null, 40, null);
                            m22924constructorimpl = fromJson2;
                        }
                        emptyList2 = (List) m22924constructorimpl;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                            break;
                        } catch (Throwable th4) {
                            throw th4;
                            break;
                        }
                    }
                } catch (IOException unused2) {
                    emptyList2 = CollectionsKt.emptyList();
                }
                arrayList.add(new WizardShowcaseViewModel.ShowcaseComponent(booleanValue, key, name, emptyList2));
                i2 = 8192;
            }
            mutableLiveData = wizardShowcaseViewModel.mShowcaseComponentsLiveData;
            mutableLiveData.setValue(arrayList);
            return Unit.INSTANCE;
        } finally {
        }
    }
}
