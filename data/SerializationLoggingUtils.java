package com.moneyfarm.data;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.reporting.ErrorTracker;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* compiled from: SerializationUtils.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JH\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/data/SerializationLoggingUtils;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "TAG", "", "log", "", "operation", "Lcom/moneyfarm/data/SerializationLoggingUtils$Operation;", "type", "kotlinxError", "", "gsonError", "Ljava/lang/Exception;", "Lkotlin/Exception;", "gsonResult", "", "responseSnippet", "Operation", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SerializationLoggingUtils implements KoinComponent {
    public static final SerializationLoggingUtils INSTANCE = new SerializationLoggingUtils();
    private static final String TAG = "[Response Converter]";

    private SerializationLoggingUtils() {
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* compiled from: SerializationUtils.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/data/SerializationLoggingUtils$Operation;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Serialization", "Deserialization", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Operation extends Enum<Operation> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Operation[] $VALUES;
        public static final Operation Serialization = new Operation("Serialization", 0, "Serialization");
        public static final Operation Deserialization = new Operation("Deserialization", 1, "Deserialization");

        private static final /* synthetic */ Operation[] $values() {
            return new Operation[]{Serialization, Deserialization};
        }

        public static EnumEntries<Operation> getEntries() {
            return $ENTRIES;
        }

        public static Operation valueOf(String str) {
            return (Operation) Enum.valueOf(Operation.class, str);
        }

        public static Operation[] values() {
            return (Operation[]) $VALUES.clone();
        }

        private Operation(String str, int i, String str2) {
            super(str, i);
        }

        static {
            Operation[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public static /* synthetic */ void log$default(SerializationLoggingUtils serializationLoggingUtils, Operation operation, String str, Throwable th, Exception exc, Object obj, String str2, int i, Object obj2) {
        if ((i & 8) != 0) {
            exc = null;
        }
        if ((i & 16) != 0) {
            obj = null;
        }
        if ((i & 32) != 0) {
            str2 = null;
        }
        serializationLoggingUtils.log(operation, str, th, exc, obj, str2);
    }

    public final void log(Operation operation, String type, Throwable kotlinxError, Exception gsonError, Object gsonResult, String responseSnippet) {
        String str;
        Object m22924constructorimpl;
        Scope rootScope;
        Class<ErrorTracker> cls;
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(kotlinxError, "kotlinxError");
        if (gsonError != null) {
            str = "Gson " + operation + " also failed.\nError: " + Reflection.getOrCreateKotlinClass(gsonError.getClass()).getQualifiedName() + ": " + gsonError.getMessage();
        } else {
            str = "Gson " + operation + " succeeded.";
        }
        MfErrorEntity.SerializationError serializationError = new MfErrorEntity.SerializationError(new Throwable(StringsKt.trimIndent("\n            Kotlinx " + operation + " failed for " + type + ".\n            Error: " + Reflection.getOrCreateKotlinClass(kotlinxError.getClass()).getQualifiedName() + ": " + kotlinxError.getMessage() + "\n            Falling back to Gson.\n            " + str + "\n        ")));
        try {
            Result.Companion companion = Result.INSTANCE;
            SerializationLoggingUtils serializationLoggingUtils = this;
            SerializationLoggingUtils serializationLoggingUtils2 = this;
            if (serializationLoggingUtils2 instanceof KoinScopeComponent) {
                rootScope = ((KoinScopeComponent) serializationLoggingUtils2).getScope();
                cls = ErrorTracker.class;
            } else {
                rootScope = serializationLoggingUtils2.getKoin().getScopeRegistry().getRootScope();
                cls = ErrorTracker.class;
            }
            m22924constructorimpl = Result.m22924constructorimpl((ErrorTracker) rootScope.get(Reflection.getOrCreateKotlinClass(cls), null, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m22931isSuccessimpl(m22924constructorimpl)) {
            ((ErrorTracker) m22924constructorimpl).trackError(serializationError);
        }
        if (Result.m22927exceptionOrNullimpl(m22924constructorimpl) != null) {
            Log.e(TAG, "Exception:", serializationError.getCause());
        }
    }
}
