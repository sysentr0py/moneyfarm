package com.moneyfarm.data.mappers;

import android.os.OperationCanceledException;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.data.http.MfError;
import com.moneyfarm.domain.entities.MalformedContractException;
import com.moneyfarm.domain.entities.error.ErrorReporting;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.io.IOException;
import java.lang.reflect.Type;
import java.net.BindException;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import retrofit2.HttpException;

/* compiled from: ApiExceptionMapper.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\u0012\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0002j\u0002`\u0003H\u0016J(\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010\u0011\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J\u0012\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u0010\u0015\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0016H\u0002J\u0014\u0010\u0017\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0018\u001a\u00020\u0004H\u0016¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "<init>", "()V", "mapFrom", "from", "createReport", "Lcom/moneyfarm/domain/entities/error/ErrorReporting;", "request", "Lokhttp3/Request;", "withBody", "", "responseBody", "", "requestUrl", "requestBodyToString", "requestBody", "Lokhttp3/RequestBody;", "responseBodyToString", "Lokhttp3/ResponseBody;", "mapTo", TypedValues.TransitionType.S_TO, "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ApiExceptionMapper implements Mapper<Exception, MfErrorEntity> {
    private static final int BAD_REQUEST_STATUS_CODE = 400;
    private static final IntRange INTERNAL_ERROR_STATUS_CODE_RANGE = RangesKt.until(500, 600);
    private static final int MAINTENANCE_STATUS_CODE = 503;
    private static final int NOT_FOUND_STATUS_CODE = 404;
    private static final String PASSWORD = "\"password\":";
    private static final int UNAUTHORIZED_STATUS_CODE = 401;

    @Override // com.moneyfarm.domain.mapper.Mapper
    public MfErrorEntity mapFrom(Exception from) {
        MfError mfError;
        List emptyList;
        MfErrorEntity.UnknownServerError unknownServerError;
        Object m22924constructorimpl;
        Response raw;
        Intrinsics.checkNotNullParameter(from, "from");
        if (from instanceof HttpException) {
            HttpException httpException = (HttpException) from;
            retrofit2.Response<?> response = httpException.response();
            String responseBodyToString = responseBodyToString(response != null ? response.errorBody() : null);
            retrofit2.Response<?> response2 = httpException.response();
            Request request = (response2 == null || (raw = response2.raw()) == null) ? null : raw.request();
            int code = httpException.code();
            try {
                SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
                Type type = new TypeToken<MfError>() { // from class: com.moneyfarm.data.mappers.ApiExceptionMapper$mapFrom$$inlined$deserializeWithFallback$1
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Json kotlinxJson = serializationUtils.getKotlinxJson();
                    kotlinxJson.getSerializersModule();
                    m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson.decodeFromString(MfError.INSTANCE.serializer(), responseBodyToString));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
                }
                Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
                if (m22927exceptionOrNullimpl != null) {
                    Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(responseBodyToString, type);
                    SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
                    SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
                    String simpleName = Reflection.getOrCreateKotlinClass(MfError.class).getSimpleName();
                    if (simpleName == null) {
                        simpleName = "Unknown";
                    }
                    SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName, m22927exceptionOrNullimpl, null, fromJson, null, 40, null);
                    m22924constructorimpl = fromJson;
                }
                mfError = (MfError) m22924constructorimpl;
            } catch (Exception unused) {
                mfError = null;
            }
            if (mfError == null) {
                mfError = new MfError((String) null, (String) null, 3, (DefaultConstructorMarker) null);
            }
            if (code == 400) {
                unknownServerError = new MfErrorEntity.BadRequest(mfError.getErrorDescription(), code, mfError.getError(), createReport(request, true, responseBodyToString));
            } else if (code == 401) {
                unknownServerError = new MfErrorEntity.AuthenticationFailed(code, mfError.getError(), createReport$default(this, request, false, null, 6, null));
            } else {
                Request request2 = request;
                if (code == NOT_FOUND_STATUS_CODE) {
                    unknownServerError = new MfErrorEntity.NotFound(code, mfError.getError(), createReport(request2, true, responseBodyToString));
                } else if (code == 503) {
                    unknownServerError = new MfErrorEntity.ServerMaintenance(code);
                } else {
                    IntRange intRange = INTERNAL_ERROR_STATUS_CODE_RANGE;
                    int first = intRange.getFirst();
                    if (code <= intRange.getLast() && first <= code) {
                        unknownServerError = new MfErrorEntity.InternalServerError(mfError.getErrorDescription(), code, mfError.getError(), createReport(request2, true, responseBodyToString));
                    } else {
                        String error = mfError.getError();
                        String errorDescription = mfError.getErrorDescription();
                        if (errorDescription == null || (emptyList = CollectionsKt.listOf(errorDescription)) == null) {
                            emptyList = CollectionsKt.emptyList();
                        }
                        unknownServerError = new MfErrorEntity.UnknownServerError(code, error, createReport(request2, true, responseBodyToString), emptyList);
                    }
                }
            }
            return unknownServerError;
        }
        if (from instanceof JsonSyntaxException) {
            return new MfErrorEntity.ParsingError(from);
        }
        if ((from instanceof OperationCanceledException) || (from instanceof androidx.core.os.OperationCanceledException)) {
            return new MfErrorEntity.Canceled(from);
        }
        if ((from instanceof UnknownHostException) || (from instanceof BindException) || (from instanceof ConnectException) || (from instanceof HttpRetryException) || (from instanceof NoRouteToHostException) || (from instanceof PortUnreachableException) || (from instanceof SocketException) || (from instanceof UnknownServiceException)) {
            return new MfErrorEntity.Offline(from);
        }
        return from instanceof SocketTimeoutException ? new MfErrorEntity.RequestTimeout(from) : from instanceof MalformedContractException ? new MfErrorEntity.MalformedContractException(((MalformedContractException) from).getException()) : new MfErrorEntity.Undefined(from);
    }

    private final ErrorReporting createReport(Request request, boolean withBody, String responseBody) {
        String str;
        String requestUrl = requestUrl(request);
        if (withBody) {
            str = requestBodyToString(request != null ? request.body() : null);
        } else {
            str = null;
        }
        if (!withBody) {
            responseBody = null;
        }
        return new ErrorReporting(requestUrl, str, responseBody);
    }

    static /* synthetic */ ErrorReporting createReport$default(ApiExceptionMapper apiExceptionMapper, Request request, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return apiExceptionMapper.createReport(request, z, str);
    }

    private final String requestUrl(Request request) {
        return String.valueOf(request != null ? request.url() : null);
    }

    private final String requestBodyToString(RequestBody requestBody) {
        if (requestBody == null) {
            return "";
        }
        try {
            Buffer buffer = new Buffer();
            requestBody.writeTo(buffer);
            String readUtf8 = buffer.readUtf8();
            if (!StringsKt.contains$default((CharSequence) readUtf8, (CharSequence) PASSWORD, false, 2, (Object) null)) {
                return readUtf8;
            }
            int indexOf$default = StringsKt.indexOf$default((CharSequence) readUtf8, "\"", StringsKt.indexOf$default((CharSequence) readUtf8, PASSWORD, 0, false, 6, (Object) null) + 11, false, 4, (Object) null) + 1;
            return StringsKt.replaceRange((CharSequence) readUtf8, indexOf$default, StringsKt.indexOf$default((CharSequence) readUtf8, "\"", indexOf$default, false, 4, (Object) null), (CharSequence) "***").toString();
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    private final String responseBodyToString(ResponseBody responseBody) {
        if (responseBody == null) {
            return "";
        }
        try {
            return responseBody.string();
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Exception mapTo(MfErrorEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("Not used");
    }
}
